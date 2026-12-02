package p414v7;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p041E6.C0918q;

/* renamed from: v7.g0 */
/* loaded from: classes.dex */
public final class C11595g0 implements KSerializer {

    /* renamed from: a */
    public static final C11595g0 f49233a = new C11595g0();

    /* renamed from: b */
    public static final C11557A f49234b = AbstractC11572P.m18850a("kotlin.UByte", C11600j.f49241a);

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        return new C0918q(decoder.mo15796r(f49234b).mo15798y());
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return f49234b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        encoder.mo15810q(f49234b).mo15806k(((C0918q) obj).f3281m);
    }
}
