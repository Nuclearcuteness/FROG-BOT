package p423w7;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p195W6.AbstractC5444k;
import p195W6.C5457x;
import p316k1.AbstractC8970b;
import p414v7.C11588d;
import p431x7.C11914c;
import p431x7.C11934w;

/* renamed from: w7.G */
/* loaded from: classes3.dex */
public abstract class AbstractC11843G implements KSerializer {
    private final KSerializer tSerializer;

    public AbstractC11843G(C11588d c11588d) {
        this.tSerializer = c11588d;
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        InterfaceC11855l m15019d = AbstractC8970b.m15019d(decoder);
        return m15019d.mo19042c().m19037a(this.tSerializer, transformDeserialize(m15019d.mo19043t()));
    }

    @Override // kotlinx.serialization.KSerializer
    public SerialDescriptor getDescriptor() {
        return this.tSerializer.getDescriptor();
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(obj, "value");
        InterfaceC11861r m15020e = AbstractC8970b.m15020e(encoder);
        AbstractC11847d mo19057c = m15020e.mo19057c();
        KSerializer kSerializer = this.tSerializer;
        AbstractC5444k.m9028h(mo19057c, "json");
        AbstractC5444k.m9028h(kSerializer, "serializer");
        C5457x c5457x = new C5457x();
        new C11934w(mo19057c, new C11914c(1, c5457x), 1).mo15811s(kSerializer, obj);
        Object obj2 = c5457x.f22113m;
        if (obj2 != null) {
            m15020e.mo19058x(transformSerialize((AbstractC11857n) obj2));
        } else {
            AbstractC5444k.m9032l("result");
            throw null;
        }
    }

    public abstract AbstractC11857n transformDeserialize(AbstractC11857n abstractC11857n);

    public AbstractC11857n transformSerialize(AbstractC11857n abstractC11857n) {
        AbstractC5444k.m9028h(abstractC11857n, "element");
        return abstractC11857n;
    }
}
