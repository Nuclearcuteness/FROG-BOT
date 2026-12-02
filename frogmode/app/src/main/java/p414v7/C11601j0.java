package p414v7;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p041E6.C0921t;

/* renamed from: v7.j0 */
/* loaded from: classes.dex */
public final class C11601j0 implements KSerializer {

    /* renamed from: a */
    public static final C11601j0 f49243a = new C11601j0();

    /* renamed from: b */
    public static final C11557A f49244b = AbstractC11572P.m18850a("kotlin.UInt", C11561E.f49173a);

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        return new C0921t(decoder.mo15796r(f49244b).mo15797v());
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return f49244b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        encoder.mo15810q(f49244b).mo15809p(((C0921t) obj).f3286m);
    }
}
