package p423w7;

import java.util.Map;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p195W6.AbstractC5444k;
import p316k1.AbstractC8970b;
import p333m0.AbstractC10108l;
import p414v7.C11589d0;

/* renamed from: w7.C */
/* loaded from: classes.dex */
public final class C11839C implements KSerializer {

    /* renamed from: a */
    public static final C11839C f50134a = new C11839C();

    /* renamed from: b */
    public static final C11838B f50135b = C11838B.f50131b;

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        AbstractC8970b.m15019d(decoder);
        return new C11869z((Map) AbstractC10108l.m16109L(C11589d0.f49223a, C11859p.f50174a).deserialize(decoder));
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return f50135b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        C11869z c11869z = (C11869z) obj;
        AbstractC5444k.m9028h(c11869z, "value");
        AbstractC8970b.m15020e(encoder);
        AbstractC10108l.m16109L(C11589d0.f49223a, C11859p.f50174a).serialize(encoder, c11869z);
    }
}
