package steve6472.nebula;

import imgui.ImDrawList;
import imgui.ImGui;
import imgui.ImVec2;
import imgui.flag.*;
import imgui.type.ImBoolean;
import imgui.type.ImString;
import steve6472.core.setting.BoolSetting;
import steve6472.core.setting.Setting;
import steve6472.core.util.ColorUtil;
import steve6472.flare.FlareConstants;
import steve6472.flare.registry.BuiltInFlareRegistries;
import steve6472.flare.ui.font.render.*;
import steve6472.nebula.component.ComponentBase;
import steve6472.nebula.component.HiddenComponent;
import steve6472.nebula.component.Properties;
import steve6472.nebula.component.impl.Screen;
import steve6472.nebula.component.impl.TextComponent;
import steve6472.nebula.component.impl.button.Button;
import steve6472.nebula.component.impl.panel.AbsoluteLayout;
import steve6472.nebula.component.impl.panel.GridLayout;
import steve6472.nebula.component.impl.shape.Rectangle;
import steve6472.nebula.component.propertytype.*;
import steve6472.nebula.view.property.ChildProperty;
import steve6472.nebula.view.property.Property;

import java.util.*;
import java.util.function.Supplier;

import static steve6472.nebula.component.impl.TextComponent.findStyle;

/**
 * Created by steve6472
 * Date: 12/28/2026
 * Project: Nebula <br>
 *
 */
public class ImGuiDebug
{
    private static ComponentBase explorerSelected = null;
    private static final List<Runnable> afterExplorer = new ArrayList<>();
    private static final ImBoolean showComponentTypes = new ImBoolean(false);

    private static final Map<String, Supplier<ComponentBase>> COMPONENT_CONSTRUCTORS = new LinkedHashMap<>();

    static
    {
        COMPONENT_CONSTRUCTORS.put("AbsoluteLayout", AbsoluteLayout::new);
        COMPONENT_CONSTRUCTORS.put("GridLayout", GridLayout::new);
        COMPONENT_CONSTRUCTORS.put("Rectangle", Rectangle::new);
        COMPONENT_CONSTRUCTORS.put("Button", Button::new);
        COMPONENT_CONSTRUCTORS.put("TextComponent", TextComponent::new);
    }

    public static void render()
    {
        if (!FlareConstants.SystemProperties.booleanProperty(FlareConstants.SystemProperties.ENABLE_IM_GUI))
            return;

//        ImGui.showDemoWindow();

        ImGui.begin("Main");

        if (ImGui.beginTabBar("MainBar"))
        {
            if (ImGui.beginTabItem("Explorer"))
            {
                explorer();
                ImGui.endTabItem();
            }
            if (ImGui.beginTabItem("Font Settings"))
            {
                fontSettings();
                ImGui.endTabItem();
            }
            ImGui.endTabBar();
        }
        ImGui.end();
    }

    public static void reload()
    {

    }

    private static void fontSettings()
    {
        BuiltInFlareRegistries.FONT_DEBUG_SETTINGS.listElements().forEach(ref -> {
            Setting<?, ?> setting = ref.value();
            if (setting instanceof BoolSetting boolSetting)
            {
                ImBoolean imBoolean = new ImBoolean(boolSetting.get());
                ImGui.checkbox(boolSetting.key().toString(), imBoolean);
                boolSetting.set(imBoolean.get());
            } else
            {
                ImGui.textColored(0xff0000a0, "Unknown type");
                ImGui.sameLine();
                ImGui.textColored(0xff0000ff, setting.getClass().getSimpleName());
            }
        });
    }

    private static void explorer()
    {
        ImGui.getStyle().removeTreeLinesFlags(ImGuiTreeNodeFlags.DrawLinesNone);
        ImGui.getStyle().addTreeLinesFlags(ImGuiTreeNodeFlags.DrawLinesFull);

        ImGui.beginChild("left pane", 250, 0, ImGuiChildFlags.ResizeX | ImGuiChildFlags.Borders);
        ImGui.checkbox("Show type names", showComponentTypes);
        iterateForExplorer(Nebula.SCREEN);
        ImGui.endChild();
        ImGui.sameLine();

        for (Runnable runnable : afterExplorer)
        {
            runnable.run();
        }
        afterExplorer.clear();

        ImGui.beginChild("item view", 0, -ImGui.getFrameHeightWithSpacing());

        if (explorerSelected == null)
        {
            ImGui.text("Select component");
            ImGui.endChild();
            return;
        }

        explorerSelected.getPropertyGroups().forEach((key, group) ->
        {
            if (group.getProperties().isEmpty())
                return;

            if (ImGui.collapsingHeader(key.toString()))
            {
                if (ImGui.beginTable("##properties", 2, ImGuiTableFlags.Resizable))
                {
                    ImGui.tableSetupColumn("", ImGuiTableColumnFlags.WidthFixed);
                    ImGui.tableSetupColumn("", ImGuiTableColumnFlags.WidthFixed);
                    group.getProperties().forEach((key1, value) ->
                    {
                        // Skip child properties
                        if (value instanceof ChildProperty<?>)
                            return;

                        ImGui.tableNextRow();
                        ImGui.tableSetColumnIndex(0);
                        ImGui.alignTextToFramePadding();
                        ImGui.text(key1.toString());
                        ImGui.tableSetColumnIndex(1);
                        showProperty(explorerSelected, key1, value);
                    });
                    ImGui.endTable();
                }
            }
        });

        ImGui.separatorText("Actual");
        ImGui.text("X: " + explorerSelected.actualX);
        ImGui.text("Y: " + explorerSelected.actualY);
        ImGui.text("Width: " + explorerSelected.actualWidth);
        ImGui.text("Height: " + explorerSelected.actualHeight);
        ImGui.text("Scale: " + explorerSelected.actualScale);

//        ImGui.separatorText("Raw toString output");
//        ImGui.text(explorerSelected.toString());


        ImGui.endChild();
    }

    // I'm too lazy to figure out what I did wrong
    private static ComponentBase componentPopupFor = null;
    private static void iterateForExplorer(ComponentBase component)
    {
        int flags = ImGuiTreeNodeFlags.OpenOnArrow | ImGuiTreeNodeFlags.DrawLinesFull | ImGuiTreeNodeFlags.SpanAvailWidth | ImGuiTreeNodeFlags.OpenOnDoubleClick;
        flags |= explorerSelected == component ? ImGuiTreeNodeFlags.Selected : 0;

        if (component.getChildren().isEmpty() || (component.getChildren().size() == 1 && component.getChildren().getFirst() instanceof HiddenComponent))
            flags |= ImGuiTreeNodeFlags.Leaf;

        String label = component.getClass().getSimpleName();
        String name = component.getProperty(Properties.Common.NAME).get();
        if (!label.equals(name))
        {
            if (showComponentTypes.get())
            {
                label = "[" + label + "] " + name;
            } else
            {
                label = name;
            }
        } else
        {
            label = "[" + label + "]";
        }

        boolean isOpen = ImGui.treeNodeEx("##" + component.hashCode(), flags, label);

        if (ImGui.isItemClicked(ImGuiMouseButton.Right))
        {
            ImGui.openPopup("component_popup");
            componentPopupFor = component;
        }

        if (ImGui.beginPopup("component_popup"))
        {
            if (component == componentPopupFor)
            {
                // Remove button
                if (component instanceof Screen) ImGui.beginDisabled();
                if (ImGui.selectable("Remove"))
                {
                    afterExplorer.add(() -> {
                        component.getParent().getChildren().remove(component);
                        if (explorerSelected == component)
                            explorerSelected = null;
                    });
                }
                if (component instanceof Screen) ImGui.endDisabled();

                // Move Up button
                if (component.getParent() == null || component.getParent().getChildren().indexOf(component) <= 0) ImGui.beginDisabled();
                if (ImGui.selectable("Move Up"))
                {
                    afterExplorer.add(() ->
                    {
                        int index = component.getParent().getChildren().indexOf(component);
                        component.getParent().getChildren().remove(component);
                        component.getParent().getChildren().add(index - 1, component);
                        if (explorerSelected == component)
                            explorerSelected = null;
                    });
                }
                if (component.getParent() == null || component.getParent().getChildren().indexOf(component) <= 0) ImGui.endDisabled();

                // Move Down button
                if (component.getParent() == null || component.getParent().getChildren().indexOf(component) >= component.getParent().getChildren().size() - 1) ImGui.beginDisabled();
                if (ImGui.selectable("Move Down"))
                {
                    afterExplorer.add(() ->
                    {
                        int index = component.getParent().getChildren().indexOf(component);
                        component.getParent().getChildren().remove(component);
                        component.getParent().getChildren().add(index + 1, component);
                        if (explorerSelected == component)
                            explorerSelected = null;
                    });
                }
                if (component.getParent() == null || component.getParent().getChildren().indexOf(component) >= component.getParent().getChildren().size() - 1) ImGui.endDisabled();

                ImGui.separatorText("Add Component");
                COMPONENT_CONSTRUCTORS.forEach((componentName, constructor) ->
                {
                    if (ImGui.selectable(componentName))
                    {
                        ComponentBase newComponent = constructor.get();
                        component.addComponent(newComponent);
                    }
                });
            }

            ImGui.endPopup();
        }

        if (ImGui.isItemHovered() || component == explorerSelected)
        {
            final int orangeBackgroundSize = 2;
            ImDrawList drawList = ImGui.getBackgroundDrawList();
            drawList
                .addRectFilled(
                    component.actualX - orangeBackgroundSize,
                    component.actualY - orangeBackgroundSize,
                    component.actualX + component.actualWidth + orangeBackgroundSize,
                    component.actualY + component.actualHeight + orangeBackgroundSize,
                    0x3030c0e0);

            drawList
                .addRectFilled(
                    component.actualX,
                    component.actualY,
                    component.actualX + component.actualWidth,
                    component.actualY + component.actualHeight,
                    0xc0958040);

            Margin margin = component.getProperty(Properties.Layout.MARGIN).get();

            int colPos = 0xc0e88600;
            int colNeg = 0xc0343695;

            drawList
                .addRectFilled(
                    component.actualX - margin.left().get(),
                    component.actualY,
                    component.actualX,
                    component.actualY + component.actualHeight,
                    margin.left().get() > 0 ? colPos : colNeg);

            drawList
                .addRectFilled(
                    component.actualX,
                    component.actualY - margin.top().get(),
                    component.actualX + component.actualWidth,
                    component.actualY,
                    margin.top().get() > 0 ? colPos : colNeg);

            drawList
                .addRectFilled(
                    component.actualX + component.actualWidth,
                    component.actualY,
                    component.actualX + component.actualWidth + margin.right().get(),
                    component.actualY + component.actualHeight,
                    margin.right().get() > 0 ? colPos : colNeg);

            drawList
                .addRectFilled(
                    component.actualX,
                    component.actualY + component.actualHeight,
                    component.actualX + component.actualWidth,
                    component.actualY + component.actualHeight + margin.bottom().get(),
                    margin.bottom().get() > 0 ? colPos : colNeg);

        }

        if (ImGui.isItemClicked() && !ImGui.isItemToggledOpen())
            explorerSelected = component;

        if (isOpen)
        {
            for (ComponentBase child : component.getChildren())
            {
                if (child instanceof HiddenComponent)
                    continue;

                iterateForExplorer(child);
            }
            ImGui.treePop();
        }
    }

    @SuppressWarnings({"rawtypes", "unchecked", "ConstantValue"})
    private static void showProperty(ComponentBase component, TypedKey key, Property property)
    {
        switch (property.get())
        {
            case ARGB obj ->
            {
                float[] colors = ColorUtil.getColors(obj.value);
                ImGui.colorEdit4("ARGB##" + property.hashCode(), colors, ImGuiColorEditFlags.NoInputs | ImGuiColorEditFlags.AlphaBar);
                ARGB newObj = new ARGB(ColorUtil.getColor(colors[0], colors[1], colors[2], colors[3]));
                property.set(newObj);
            }
            case Dimension obj ->
            {
                if (component instanceof Screen) ImGui.beginDisabled();
                int[] anInt = new int[] {obj.value()};
                ImGui.dragInt("##" + property.hashCode(), anInt, 0.4f);
                ImGui.sameLine();
                ImBoolean bool = new ImBoolean(obj.isAuto());
                ImGui.checkbox("Auto##" + property.hashCode(), bool);
                property.set(new Dimension(bool.get(), anInt[0], obj.type()));
                if (component instanceof Screen) ImGui.endDisabled();
            }
            case Scale obj ->
            {
                double[] val = new double[] {obj.value()};
                ImGui.sliderScalar("##" + property.hashCode(), val, 0.5f, 2f, "%.2f");
                ImGui.sameLine();
                ImBoolean bool = new ImBoolean(obj.isAuto());
                ImGui.checkbox("Auto##" + property.hashCode(), bool);
                property.set(new Scale(bool.get(), val[0]));
            }
            case Integer obj ->
            {
                Integer min = null;
                Integer max = null;

                // Special range handling for column and row
                if (key.value().equals(Properties.Layout.COLUMN.value()))
                {
                    min = 0;
                    max = component.getParent().getProperty(Properties.Grid.COLUMN_DEFINITIONS).get().list().size() - 1;
                } else if (key.value().equals(Properties.Layout.ROW.value()))
                {
                    min = 0;
                    max = component.getParent().getProperty(Properties.Grid.ROW_DEFINITIONS).get().list().size() - 1;
                }

                int[] anInt = new int[] {obj};
                if (min != null && max != null)
                    ImGui.dragInt("##" + property.hashCode(), anInt, 0.2f, min, max);
                else if (min != null)
                    ImGui.dragInt("##" + property.hashCode(), anInt, 0.2f, min);
                else
                    ImGui.dragInt("##" + property.hashCode(), anInt, 0.2f);
                property.set(anInt[0]);
            }
            case String obj -> {
                ImString text = new ImString(obj);
                text.resize(32);
                ImGui.inputText("##" + property.hashCode(), text);
                property.set(text.get());
            }
            case Text _ -> showTextProperty(property);
            case Margin obj -> showMarginProperty(obj);
            case Visibility obj -> enumSlider(property, obj);
            case HorizontalAlignment obj -> enumSlider(property, obj);
            case VerticalAlignment obj -> enumSlider(property, obj);
            default ->
            {
                ImGui.textColored(0xff0000a0, "Unknown type");
                ImGui.sameLine();
                ImGui.textColored(0xff0000ff, property.get().getClass().getSimpleName());
            }
        }
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    private static void enumSlider(Property property, Enum<?> type)
    {
        Enum obj = (Enum) property.get();
        Enum[] values = type.getClass().getEnumConstants();
        int[] arr = new int[1];
        arr[0] = obj.ordinal();
        ImGui.sliderInt("##" + property.hashCode(), arr, 0, values.length - 1, values[arr[0]].name());
        property.set(values[arr[0]]);
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    private static <T extends Enum<T>> T enumSlider(T obj, Class<T> type, String label)
    {
        Enum[] values = type.getEnumConstants();
        int[] arr = new int[1];
        arr[0] = obj.ordinal();
        ImGui.sliderInt(label, arr, 0, values.length - 1, values[arr[0]].name());
        return (T) values[arr[0]];
    }


    private static void showTextProperty(Property<Text> property)
    {
        Text obj = property.get();

        ImGui.separatorText("Text");

        ImString text = new ImString(obj.parts().getFirst().text());
        text.resize(64);
        ImGui.inputText("Message##" + property.hashCode(), text);

        float[] size = new float[] {obj.parts().getFirst().size()};
        ImGui.dragFloat("Size##" + property.hashCode(), size, 0.4f);

        ImGui.separatorText("Text Part");

        float[] textSize = new float[] {obj.textSize()};
        ImGui.dragFloat("Text Size##" + property.hashCode(), textSize, 0.4f);

        float[] maxWidth = new float[] {obj.maxWidth()};
        ImGui.dragFloat("Max Width##" + property.hashCode(), maxWidth, 0.4f);

        float[] maxHeight = new float[] {obj.maxHeight()};
        ImGui.dragFloat("Max Height##" + property.hashCode(), maxHeight, 0.4f);

        Anchor2D anchor = enumSlider(obj.anchor(), Anchor2D.class, "Anchor##" + property.hashCode());
        Align align = enumSlider(obj.align(), Align.class, "Align##" + property.hashCode());

        float[] lineGapOffset = new float[] {obj.lineGapOffset()};
        ImGui.dragFloat("Line Hap Offset##" + property.hashCode(), lineGapOffset, 0.4f);

        ImBoolean forceSingleLine = new ImBoolean(obj.forceSingleLine());
        ImGui.checkbox("Force Single Line##" + property.hashCode(), forceSingleLine);

        VerticalAnchorMode verticalAnchor = enumSlider(obj.verticalAnchor(), VerticalAnchorMode.class, "Vertical Anchor Mode##" + property.hashCode());

        property.set(new Text(
            new ArrayList<>(
                List.of(
                    new TextPart(text.get(), findStyle(NebulaConstants.key("tiny_pixie2")))
                )
            ),
            textSize[0],
            maxWidth[0],
            maxHeight[0],
            anchor,
            align,
            lineGapOffset[0],
            forceSingleLine.get(),
            verticalAnchor
        ));
    }

    private static void showMarginProperty(Margin obj)
    {
        int[] marginLeft = new int[] {obj.left().get()};
        int[] marginRight = new int[] {obj.right().get()};
        int[] marginTop = new int[] {obj.top().get()};
        int[] marginBottom = new int[] {obj.bottom().get()};

        switch (obj.ratio())
        {
            case UNIFORM -> {
                marginRight = marginLeft;
                //noinspection SuspiciousNameCombination
                marginTop = marginLeft;
                //noinspection SuspiciousNameCombination
                marginBottom = marginLeft;
            }
            case TWO_SIDED -> {
                marginRight = marginLeft;
                marginTop = marginBottom;
            }
        }

        // A table with pretty icons
        if (ImGui.beginTable("##margin", 2, ImGuiTableFlags.Borders | ImGuiTableFlags.NoHostExtendX))
        {
            ImVec2 startPos;
            ImDrawList drawlist = ImGui.getWindowDrawList();
            final int dragIntWidth = 64;

            ImGui.tableSetupColumn("", ImGuiTableColumnFlags.WidthFixed);
            ImGui.tableSetupColumn("", ImGuiTableColumnFlags.WidthFixed);

            ImGui.tableNextRow();
            ImGui.tableSetColumnIndex(0);
            ImGui.alignTextToFramePadding();
            startPos = ImGui.getCursorScreenPos();
            startPos = startPos.plus(0, 3);
            drawlist.addRect(startPos.x, startPos.y, startPos.x + 13, startPos.y + 13, 0xffffffff);
            drawlist.addRectFilled(startPos.x, startPos.y, startPos.x + 4, startPos.y + 13, 0xffffffff);
            ImGui.sameLine(17);
            ImGui.setNextItemWidth(dragIntWidth);
            ImGui.dragInt("##" + obj.left().hashCode(), marginLeft, 0.4f);

            ImGui.tableSetColumnIndex(1);
            ImGui.alignTextToFramePadding();
            startPos = ImGui.getCursorScreenPos();
            startPos = startPos.plus(0, 3);
            drawlist.addRect(startPos.x, startPos.y, startPos.x + 13, startPos.y + 13, 0xffffffff);
            drawlist.addRectFilled(startPos.x + 9, startPos.y, startPos.x + 13, startPos.y + 13, 0xffffffff);
            ImGui.sameLine(17);
            ImGui.setNextItemWidth(dragIntWidth);
            if (obj.ratio() != Margin.Ratio.INDIVIDUAL) ImGui.beginDisabled();
            ImGui.dragInt("##" + obj.right().hashCode(), marginRight, 0.4f);
            if (obj.ratio() != Margin.Ratio.INDIVIDUAL) ImGui.endDisabled();

            ImGui.tableNextRow();
            ImGui.tableSetColumnIndex(0);
            ImGui.alignTextToFramePadding();
            startPos = ImGui.getCursorScreenPos();
            startPos = startPos.plus(0, 3);
            drawlist.addRect(startPos.x, startPos.y, startPos.x + 13, startPos.y + 13, 0xffffffff);
            drawlist.addRectFilled(startPos.x, startPos.y, startPos.x + 13, startPos.y + 4, 0xffffffff);
            ImGui.sameLine(17);
            ImGui.setNextItemWidth(dragIntWidth);
            if (obj.ratio() == Margin.Ratio.UNIFORM) ImGui.beginDisabled();
            ImGui.dragInt("##" + obj.top().hashCode(), marginTop, 0.4f);
            if (obj.ratio() == Margin.Ratio.UNIFORM) ImGui.endDisabled();

            ImGui.tableSetColumnIndex(1);
            ImGui.alignTextToFramePadding();
            startPos = ImGui.getCursorScreenPos();
            startPos = startPos.plus(0, 3);
            drawlist.addRect(startPos.x, startPos.y, startPos.x + 13, startPos.y + 13, 0xffffffff);
            drawlist.addRectFilled(startPos.x, startPos.y + 9, startPos.x + 13, startPos.y + 13, 0xffffffff);
            ImGui.sameLine(17);
            ImGui.setNextItemWidth(dragIntWidth);
            if (obj.ratio() != Margin.Ratio.INDIVIDUAL) ImGui.beginDisabled();
            ImGui.dragInt("##" + obj.bottom().hashCode(), marginBottom, 0.4f);
            if (obj.ratio() != Margin.Ratio.INDIVIDUAL) ImGui.endDisabled();

            obj.left().set(marginLeft[0]);
            obj.right().set(marginRight[0]);
            obj.top().set(marginTop[0]);
            obj.bottom().set(marginBottom[0]);

            ImGui.endTable();
        }
        ImGui.sameLine();
        ImGui.setCursorPos(ImGui.getCursorPos().plus(0, 1));
        ImVec2 cursorPos = ImGui.getCursorPos();

        if (ImGui.button("Ratio"))
        {
            ImGui.openPopup("ratio_select_popup");
        }

        if (ImGui.beginPopup("ratio_select_popup"))
        {
            if (ImGui.selectable("Uniform"))
                obj.setUniform(marginLeft[0]);
            if (ImGui.selectable("2 sided"))
                obj.setTwoSided(marginLeft[0], marginTop[0]);
            if (ImGui.selectable("Individual"))
                obj.setIndividual(marginLeft[0], marginRight[0], marginTop[0], marginBottom[0]);
            ImGui.endPopup();
        }

        ImGui.setCursorPos(cursorPos.plus(0, 25));
        ImGui.text(obj.ratio().name());
    }
}
