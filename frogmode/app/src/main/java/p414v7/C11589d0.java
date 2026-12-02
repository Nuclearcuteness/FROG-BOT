package p414v7;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p195W6.AbstractC5444k;
import p398t7.C11140d;

/* renamed from: v7.d0 */
/* loaded from: classes.dex */
public final class C11589d0 implements KSerializer {

    /* renamed from: a */
    public static final C11589d0 f49223a = new C11589d0();

    /* renamed from: b */
    public static final C11578W f49224b = new C11578W("kotlin.String", C11140d.f47430n);

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        return decoder.mo15786C();
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return f49224b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        String str = (String) obj;
        AbstractC5444k.m9028h(str, "value");
        encoder.mo15799D(str);
    }
}
