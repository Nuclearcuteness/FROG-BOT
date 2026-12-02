package p091K4;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p195W6.AbstractC5444k;
import p333m0.AbstractC10108l;
import p383r7.C10809e;
import p406u7.InterfaceC11321a;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11572P;
import p414v7.C11574S;
import p414v7.C11589d0;
import p414v7.C11616r;
import p414v7.InterfaceC11625z;

/* renamed from: K4.Zb */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2348Zb implements InterfaceC11625z {
    public static final int $stable;
    public static final C2348Zb INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C2348Zb c2348Zb = new C2348Zb();
        INSTANCE = c2348Zb;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.remote.TmdbImage", c2348Zb, 3);
        c11574s.m18855m("file_path", true);
        c11574s.m18855m("iso_639_1", true);
        c11574s.m18855m("vote_average", true);
        descriptor = c11574s;
    }

    private C2348Zb() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        C11589d0 c11589d0 = C11589d0.f49223a;
        return new KSerializer[]{c11589d0, AbstractC10108l.m16126e0(c11589d0), C11616r.f49266a};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C2376bc deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        String str = null;
        String str2 = null;
        double d8 = 0.0d;
        boolean z8 = true;
        int i8 = 0;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            if (mo18536n == -1) {
                z8 = false;
            } else if (mo18536n == 0) {
                str = mo15789a.mo16089i(serialDescriptor, 0);
                i8 |= 1;
            } else if (mo18536n == 1) {
                str2 = (String) mo15789a.mo16093q(serialDescriptor, 1, C11589d0.f49223a, str2);
                i8 |= 2;
            } else {
                if (mo18536n != 2) {
                    throw new C10809e(mo18536n);
                }
                d8 = mo15789a.mo16094s(serialDescriptor, 2);
                i8 |= 4;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C2376bc(i8, str, str2, d8);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C2376bc c2376bc) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c2376bc, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        boolean mo16156n = mo15800a.mo16156n(serialDescriptor, 0);
        String str = c2376bc.f8560a;
        if (mo16156n || !AbstractC5444k.m9023c(str, "")) {
            mo15800a.mo16149E(serialDescriptor, 0, str);
        }
        boolean mo16156n2 = mo15800a.mo16156n(serialDescriptor, 1);
        String str2 = c2376bc.f8561b;
        if (mo16156n2 || str2 != null) {
            mo15800a.mo16150F(serialDescriptor, 1, C11589d0.f49223a, str2);
        }
        boolean mo16156n3 = mo15800a.mo16156n(serialDescriptor, 2);
        double d8 = c2376bc.f8562c;
        if (mo16156n3 || Double.compare(d8, 0.0d) != 0) {
            mo15800a.mo16160v(serialDescriptor, 2, d8);
        }
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
