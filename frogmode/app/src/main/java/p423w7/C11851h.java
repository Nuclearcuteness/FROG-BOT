package p423w7;

import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p195W6.AbstractC5444k;
import p316k1.AbstractC8970b;
import p333m0.AbstractC10108l;

/* renamed from: w7.h */
/* loaded from: classes.dex */
public final class C11851h implements KSerializer {

    /* renamed from: a */
    public static final C11851h f50150a = new C11851h();

    /* renamed from: b */
    public static final C11850g f50151b = C11850g.f50147b;

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        AbstractC8970b.m15019d(decoder);
        return new C11849f((List) AbstractC10108l.m16108K(C11859p.f50174a).deserialize(decoder));
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return f50151b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        C11849f c11849f = (C11849f) obj;
        AbstractC5444k.m9028h(c11849f, "value");
        AbstractC8970b.m15020e(encoder);
        AbstractC10108l.m16108K(C11859p.f50174a).serialize(encoder, c11849f);
    }
}
