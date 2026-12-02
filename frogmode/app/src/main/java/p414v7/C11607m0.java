package p414v7;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p041E6.C0923v;

/* renamed from: v7.m0 */
/* loaded from: classes.dex */
public final class C11607m0 implements KSerializer {

    /* renamed from: a */
    public static final C11607m0 f49251a = new C11607m0();

    /* renamed from: b */
    public static final C11557A f49252b = AbstractC11572P.m18850a("kotlin.ULong", C11567K.f49184a);

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        return new C0923v(decoder.mo15796r(f49252b).mo15790e());
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return f49252b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        encoder.mo15810q(f49252b).mo15813w(((C0923v) obj).f3288m);
    }
}
