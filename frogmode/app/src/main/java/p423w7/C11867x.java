package p423w7;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p195W6.AbstractC5444k;
import p316k1.AbstractC8970b;
import p333m0.AbstractC10108l;
import p398t7.C11142f;
import p398t7.C11144h;
import p431x7.C11927p;

/* renamed from: w7.x */
/* loaded from: classes3.dex */
public final class C11867x implements KSerializer {

    /* renamed from: a */
    public static final C11867x f50182a = new C11867x();

    /* renamed from: b */
    public static final C11142f f50183b = AbstractC10108l.m16113P("kotlinx.serialization.json.JsonNull", C11144h.f47444f, new SerialDescriptor[0]);

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        AbstractC8970b.m15019d(decoder);
        if (decoder.mo15793j()) {
            throw new C11927p("Expected 'null' literal");
        }
        return C11866w.INSTANCE;
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return f50183b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        AbstractC5444k.m9028h((C11866w) obj, "value");
        AbstractC8970b.m15020e(encoder);
        encoder.mo15802e();
    }
}
