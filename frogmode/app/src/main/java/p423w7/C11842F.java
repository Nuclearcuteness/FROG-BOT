package p423w7;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5458y;
import p316k1.AbstractC8970b;
import p333m0.AbstractC10108l;
import p398t7.C11140d;
import p398t7.C11142f;
import p431x7.AbstractC11931t;

/* renamed from: w7.F */
/* loaded from: classes.dex */
public final class C11842F implements KSerializer {

    /* renamed from: a */
    public static final C11842F f50136a = new C11842F();

    /* renamed from: b */
    public static final C11142f f50137b = AbstractC10108l.m16113P("kotlinx.serialization.json.JsonPrimitive", C11140d.f47430n, new SerialDescriptor[0]);

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        AbstractC11857n mo19043t = AbstractC8970b.m15019d(decoder).mo19043t();
        if (mo19043t instanceof AbstractC11841E) {
            return (AbstractC11841E) mo19043t;
        }
        throw AbstractC11931t.m19151d("Unexpected JSON element, expected JsonPrimitive, had " + AbstractC5458y.m9035a(mo19043t.getClass()), mo19043t.toString(), -1);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return f50137b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        AbstractC11841E abstractC11841E = (AbstractC11841E) obj;
        AbstractC5444k.m9028h(abstractC11841E, "value");
        AbstractC8970b.m15020e(encoder);
        if (abstractC11841E instanceof C11866w) {
            encoder.mo15811s(C11867x.f50182a, C11866w.INSTANCE);
        } else {
            encoder.mo15811s(C11864u.f50180a, (C11863t) abstractC11841E);
        }
    }
}
