package p057G4;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p100L4.C2792A;
import p136P7.C3591m;
import p195W6.AbstractC5444k;
import p333m0.AbstractC10108l;
import p414v7.C11578W;

/* renamed from: G4.d */
/* loaded from: classes3.dex */
public final class C1274d implements KSerializer {

    /* renamed from: a */
    public static final C1274d f4394a = new C1274d();

    /* renamed from: b */
    public static final C11578W f4395b = AbstractC10108l.m16110M("Base64ByteString");

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        C3591m c3591m = C3591m.f12992p;
        C3591m m5105j = C2792A.m5105j(decoder.mo15786C());
        if (m5105j != null) {
            return m5105j;
        }
        throw new C1263V("Field is not valid Base64");
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return f4395b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        C3591m c3591m = (C3591m) obj;
        AbstractC5444k.m9028h(c3591m, "value");
        encoder.mo15799D(c3591m.mo6591a());
    }
}
