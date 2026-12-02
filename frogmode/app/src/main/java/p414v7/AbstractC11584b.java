package p414v7;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p100L4.C2792A;
import p188W.AbstractC5147m;
import p195W6.AbstractC5433A;
import p195W6.AbstractC5444k;
import p195W6.C5438e;
import p249c7.InterfaceC6563b;
import p333m0.AbstractC10102f;
import p383r7.C10808d;
import p406u7.InterfaceC11321a;
import p406u7.InterfaceC11322b;

/* renamed from: v7.b */
/* loaded from: classes.dex */
public abstract class AbstractC11584b implements KSerializer {
    /* renamed from: a */
    public KSerializer mo17348a(Encoder encoder, Object obj) {
        AbstractC5444k.m9028h(obj, "value");
        C2792A mo15801d = encoder.mo15801d();
        InterfaceC6563b mo17350c = mo17350c();
        mo15801d.getClass();
        AbstractC5444k.m9028h(mo17350c, "baseClass");
        if (!((C5438e) mo17350c).m9018d(obj)) {
            return null;
        }
        AbstractC5433A.m9011e(1, null);
        return null;
    }

    /* renamed from: b */
    public KSerializer mo17349b(InterfaceC11321a interfaceC11321a, String str) {
        C2792A mo18535d = interfaceC11321a.mo18535d();
        InterfaceC6563b mo17350c = mo17350c();
        mo18535d.getClass();
        AbstractC5444k.m9028h(mo17350c, "baseClass");
        AbstractC5433A.m9011e(1, null);
        return null;
    }

    /* renamed from: c */
    public abstract InterfaceC6563b mo17350c();

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor descriptor = getDescriptor();
        InterfaceC11321a mo15789a = decoder.mo15789a(descriptor);
        Object obj = null;
        String str = null;
        while (true) {
            int mo18536n = mo15789a.mo18536n(getDescriptor());
            if (mo18536n == -1) {
                if (obj == null) {
                    throw new IllegalArgumentException(AbstractC5147m.m8427F("Polymorphic value has not been read for class ", str).toString());
                }
                mo15789a.mo16087b(descriptor);
                return obj;
            }
            if (mo18536n == 0) {
                str = mo15789a.mo16089i(getDescriptor(), mo18536n);
            } else {
                if (mo18536n != 1) {
                    StringBuilder sb = new StringBuilder("Invalid index in polymorphic deserialization of ");
                    if (str == null) {
                        str = "unknown class";
                    }
                    sb.append(str);
                    sb.append("\n Expected 0, 1 or DECODE_DONE(-1), but found ");
                    sb.append(mo18536n);
                    throw new C10808d(sb.toString());
                }
                if (str == null) {
                    throw new IllegalArgumentException("Cannot read polymorphic value before its type token");
                }
                obj = mo15789a.mo16095u(getDescriptor(), mo18536n, AbstractC10102f.m16053a0(this, mo15789a, str), null);
            }
        }
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        AbstractC5444k.m9028h(obj, "value");
        KSerializer m16052Z = AbstractC10102f.m16052Z(this, encoder, obj);
        SerialDescriptor descriptor = getDescriptor();
        InterfaceC11322b mo15800a = encoder.mo15800a(descriptor);
        mo15800a.mo16149E(getDescriptor(), 0, m16052Z.getDescriptor().mo15775b());
        mo15800a.mo16154i(getDescriptor(), 1, m16052Z, obj);
        mo15800a.mo16153b(descriptor);
    }
}
