package p423w7;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p041E6.C0923v;
import p129P.AbstractC3487a;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5458y;
import p266e7.AbstractC7055v;
import p266e7.AbstractC7056w;
import p316k1.AbstractC8970b;
import p333m0.AbstractC10108l;
import p414v7.C11578W;
import p414v7.C11607m0;
import p431x7.AbstractC11931t;

/* renamed from: w7.u */
/* loaded from: classes.dex */
public final class C11864u implements KSerializer {

    /* renamed from: a */
    public static final C11864u f50180a = new C11864u();

    /* renamed from: b */
    public static final C11578W f50181b = AbstractC10108l.m16110M("kotlinx.serialization.json.JsonLiteral");

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        AbstractC11857n mo19043t = AbstractC8970b.m15019d(decoder).mo19043t();
        if (mo19043t instanceof C11863t) {
            return (C11863t) mo19043t;
        }
        throw AbstractC11931t.m19151d("Unexpected JSON element, expected JsonLiteral, had " + AbstractC5458y.m9035a(mo19043t.getClass()), mo19043t.toString(), -1);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return f50181b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        C11863t c11863t = (C11863t) obj;
        AbstractC5444k.m9028h(c11863t, "value");
        AbstractC8970b.m15020e(encoder);
        boolean z8 = c11863t.f50177m;
        String str = c11863t.f50179o;
        if (z8) {
            encoder.mo15799D(str);
            return;
        }
        SerialDescriptor serialDescriptor = c11863t.f50178n;
        if (serialDescriptor != null) {
            encoder.mo15810q(serialDescriptor).mo15799D(str);
            return;
        }
        Long m12395M0 = AbstractC7056w.m12395M0(str);
        if (m12395M0 != null) {
            encoder.mo15813w(m12395M0.longValue());
            return;
        }
        C0923v m6341k0 = AbstractC3487a.m6341k0(str);
        if (m6341k0 != null) {
            encoder.mo15810q(C11607m0.f49252b).mo15813w(m6341k0.f3288m);
            return;
        }
        Double m12381w0 = AbstractC7055v.m12381w0(str);
        if (m12381w0 != null) {
            encoder.mo15803f(m12381w0.doubleValue());
            return;
        }
        Boolean bool = str.equals("true") ? Boolean.TRUE : str.equals("false") ? Boolean.FALSE : null;
        if (bool != null) {
            encoder.mo15807l(bool.booleanValue());
        } else {
            encoder.mo15799D(str);
        }
    }
}
