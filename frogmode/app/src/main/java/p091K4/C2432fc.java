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
import p414v7.C11561E;
import p414v7.C11574S;
import p414v7.C11589d0;
import p414v7.C11616r;
import p414v7.InterfaceC11625z;

/* renamed from: K4.fc */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2432fc implements InterfaceC11625z {
    public static final int $stable;
    public static final C2432fc INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C2432fc c2432fc = new C2432fc();
        INSTANCE = c2432fc;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.remote.TmdbMovie", c2432fc, 7);
        c11574s.m18855m("id", true);
        c11574s.m18855m("title", true);
        c11574s.m18855m("original_title", true);
        c11574s.m18855m("release_date", true);
        c11574s.m18855m("backdrop_path", true);
        c11574s.m18855m("overview", true);
        c11574s.m18855m("vote_average", true);
        descriptor = c11574s;
    }

    private C2432fc() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        C11589d0 c11589d0 = C11589d0.f49223a;
        return new KSerializer[]{C11561E.f49173a, AbstractC10108l.m16126e0(c11589d0), AbstractC10108l.m16126e0(c11589d0), AbstractC10108l.m16126e0(c11589d0), AbstractC10108l.m16126e0(c11589d0), AbstractC10108l.m16126e0(c11589d0), AbstractC10108l.m16126e0(C11616r.f49266a)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C2460hc deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        Double d8 = null;
        boolean z8 = true;
        int i8 = 0;
        int i9 = 0;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            switch (mo18536n) {
                case -1:
                    z8 = false;
                    break;
                case 0:
                    i9 = mo15789a.mo16096w(serialDescriptor, 0);
                    i8 |= 1;
                    break;
                case 1:
                    str = (String) mo15789a.mo16093q(serialDescriptor, 1, C11589d0.f49223a, str);
                    i8 |= 2;
                    break;
                case 2:
                    str2 = (String) mo15789a.mo16093q(serialDescriptor, 2, C11589d0.f49223a, str2);
                    i8 |= 4;
                    break;
                case 3:
                    str3 = (String) mo15789a.mo16093q(serialDescriptor, 3, C11589d0.f49223a, str3);
                    i8 |= 8;
                    break;
                case 4:
                    str4 = (String) mo15789a.mo16093q(serialDescriptor, 4, C11589d0.f49223a, str4);
                    i8 |= 16;
                    break;
                case 5:
                    str5 = (String) mo15789a.mo16093q(serialDescriptor, 5, C11589d0.f49223a, str5);
                    i8 |= 32;
                    break;
                case 6:
                    d8 = (Double) mo15789a.mo16093q(serialDescriptor, 6, C11616r.f49266a, d8);
                    i8 |= 64;
                    break;
                default:
                    throw new C10809e(mo18536n);
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C2460hc(i8, i9, str, str2, str3, str4, str5, d8);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C2460hc c2460hc) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c2460hc, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        boolean mo16156n = mo15800a.mo16156n(serialDescriptor, 0);
        int i8 = c2460hc.f8909a;
        if (mo16156n || i8 != 0) {
            mo15800a.mo16158r(0, i8, serialDescriptor);
        }
        boolean mo16156n2 = mo15800a.mo16156n(serialDescriptor, 1);
        String str = c2460hc.f8910b;
        if (mo16156n2 || str != null) {
            mo15800a.mo16150F(serialDescriptor, 1, C11589d0.f49223a, str);
        }
        boolean mo16156n3 = mo15800a.mo16156n(serialDescriptor, 2);
        String str2 = c2460hc.f8911c;
        if (mo16156n3 || str2 != null) {
            mo15800a.mo16150F(serialDescriptor, 2, C11589d0.f49223a, str2);
        }
        boolean mo16156n4 = mo15800a.mo16156n(serialDescriptor, 3);
        String str3 = c2460hc.f8912d;
        if (mo16156n4 || str3 != null) {
            mo15800a.mo16150F(serialDescriptor, 3, C11589d0.f49223a, str3);
        }
        boolean mo16156n5 = mo15800a.mo16156n(serialDescriptor, 4);
        String str4 = c2460hc.f8913e;
        if (mo16156n5 || str4 != null) {
            mo15800a.mo16150F(serialDescriptor, 4, C11589d0.f49223a, str4);
        }
        boolean mo16156n6 = mo15800a.mo16156n(serialDescriptor, 5);
        String str5 = c2460hc.f8914f;
        if (mo16156n6 || str5 != null) {
            mo15800a.mo16150F(serialDescriptor, 5, C11589d0.f49223a, str5);
        }
        boolean mo16156n7 = mo15800a.mo16156n(serialDescriptor, 6);
        Double d8 = c2460hc.f8915g;
        if (mo16156n7 || d8 != null) {
            mo15800a.mo16150F(serialDescriptor, 6, C11616r.f49266a, d8);
        }
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
