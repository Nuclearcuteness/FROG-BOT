package p423w7;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p041E6.C0907f;
import p195W6.AbstractC5444k;
import p316k1.AbstractC8970b;
import p333m0.AbstractC10108l;
import p398t7.C11139c;
import p398t7.C11142f;
import p413v6.C11553f;

/* renamed from: w7.p */
/* loaded from: classes.dex */
public final class C11859p implements KSerializer {

    /* renamed from: a */
    public static final C11859p f50174a = new C11859p();

    /* renamed from: b */
    public static final C11142f f50175b = AbstractC10108l.m16112O("kotlinx.serialization.json.JsonElement", C11139c.f47421f, new SerialDescriptor[0], new C11553f(14));

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        return AbstractC8970b.m15019d(decoder).mo19043t();
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return f50175b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        AbstractC11857n abstractC11857n = (AbstractC11857n) obj;
        AbstractC5444k.m9028h(abstractC11857n, "value");
        AbstractC8970b.m15020e(encoder);
        if (abstractC11857n instanceof AbstractC11841E) {
            encoder.mo15811s(C11842F.f50136a, abstractC11857n);
        } else if (abstractC11857n instanceof C11869z) {
            encoder.mo15811s(C11839C.f50134a, abstractC11857n);
        } else {
            if (!(abstractC11857n instanceof C11849f)) {
                throw new C0907f();
            }
            encoder.mo15811s(C11851h.f50150a, abstractC11857n);
        }
    }
}
