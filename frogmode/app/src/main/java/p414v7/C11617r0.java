package p414v7;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p195W6.AbstractC5444k;
import p248c5.AbstractC6537b;
import p284g7.C7519a;
import p398t7.C11140d;

/* renamed from: v7.r0 */
/* loaded from: classes.dex */
public final class C11617r0 implements KSerializer {

    /* renamed from: a */
    public static final C11617r0 f49268a = new C11617r0();

    /* renamed from: b */
    public static final C11578W f49269b = new C11578W("kotlin.uuid.Uuid", C11140d.f47430n);

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        String mo15786C = decoder.mo15786C();
        AbstractC5444k.m9028h(mo15786C, "uuidString");
        int length = mo15786C.length();
        if (length == 32) {
            return AbstractC6537b.m11493L(mo15786C);
        }
        if (length == 36) {
            return AbstractC6537b.m11494M(mo15786C);
        }
        throw new IllegalArgumentException("Expected either a 36-char string in the standard hex-and-dash UUID format or a 32-char hexadecimal string, but was \"" + AbstractC6537b.m11512q(mo15786C) + "\" of length " + mo15786C.length());
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return f49269b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        C7519a c7519a = (C7519a) obj;
        AbstractC5444k.m9028h(c7519a, "value");
        encoder.mo15799D(c7519a.toString());
    }
}
