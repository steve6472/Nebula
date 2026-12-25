package steve6472.nebula;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import steve6472.core.SteveCore;
import steve6472.core.network.BufferCodec;
import steve6472.core.network.BufferCodecs;
import steve6472.core.registry.Key;

import java.io.File;

/**
 * Created by steve6472
 * Date: 12/23/2026
 * Project: Nebula <br>
 *
 */
public interface NebulaConstants
{
    String NAMESPACE = "nebula";

    File NEBULA_MODULE = new File(SteveCore.MODULES, NAMESPACE);

    Key PIXEL = key("sprites/pixel");

    static Key key(String id)
    {
        return Key.withNamespace(NAMESPACE, id);
    }

    Codec<Key> NEBULA_KEY_CODEC = Key.makeCodec(NAMESPACE);
    BufferCodec<ByteBuf, Key> NEBULA_BUFFER_KEY_CODEC = BufferCodecs.makeKey(NAMESPACE);
}