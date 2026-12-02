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
import p414v7.InterfaceC11625z;

/* renamed from: K4.L6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2154L6 implements InterfaceC11625z {
    public static final int $stable;
    public static final C2154L6 INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C2154L6 c2154l6 = new C2154L6();
        INSTANCE = c2154l6;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.remote.KartoonsParser.Season", c2154l6, 7);
        c11574s.m18855m("_id", true);
        c11574s.m18855m("seasonNumber", true);
        c11574s.m18855m("title", true);
        c11574s.m18855m("releaseYear", true);
        c11574s.m18855m("slug", true);
        c11574s.m18855m("episodeCount", true);
        c11574s.m18855m("showId", true);
        descriptor = c11574s;
    }

    private C2154L6() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        C11589d0 c11589d0 = C11589d0.f49223a;
        C11561E c11561e = C11561E.f49173a;
        return new KSerializer[]{c11589d0, c11561e, AbstractC10108l.m16126e0(c11589d0), AbstractC10108l.m16126e0(c11561e), AbstractC10108l.m16126e0(c11589d0), c11561e, AbstractC10108l.m16126e0(c11589d0)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C2182N6 deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        String str = null;
        String str2 = null;
        Integer num = null;
        String str3 = null;
        String str4 = null;
        boolean z8 = true;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            switch (mo18536n) {
                case -1:
                    z8 = false;
                    break;
                case 0:
                    str = mo15789a.mo16089i(serialDescriptor, 0);
                    i8 |= 1;
                    break;
                case 1:
                    i9 = mo15789a.mo16096w(serialDescriptor, 1);
                    i8 |= 2;
                    break;
                case 2:
                    str2 = (String) mo15789a.mo16093q(serialDescriptor, 2, C11589d0.f49223a, str2);
                    i8 |= 4;
                    break;
                case 3:
                    num = (Integer) mo15789a.mo16093q(serialDescriptor, 3, C11561E.f49173a, num);
                    i8 |= 8;
                    break;
                case 4:
                    str3 = (String) mo15789a.mo16093q(serialDescriptor, 4, C11589d0.f49223a, str3);
                    i8 |= 16;
                    break;
                case 5:
                    i10 = mo15789a.mo16096w(serialDescriptor, 5);
                    i8 |= 32;
                    break;
                case 6:
                    str4 = (String) mo15789a.mo16093q(serialDescriptor, 6, C11589d0.f49223a, str4);
                    i8 |= 64;
                    break;
                default:
                    throw new C10809e(mo18536n);
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C2182N6(i8, str, i9, str2, num, str3, i10, str4);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C2182N6 c2182n6) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c2182n6, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        boolean mo16156n = mo15800a.mo16156n(serialDescriptor, 0);
        String str = c2182n6.f7947a;
        if (mo16156n || !AbstractC5444k.m9023c(str, "")) {
            mo15800a.mo16149E(serialDescriptor, 0, str);
        }
        boolean mo16156n2 = mo15800a.mo16156n(serialDescriptor, 1);
        int i8 = c2182n6.f7948b;
        if (mo16156n2 || i8 != 0) {
            mo15800a.mo16158r(1, i8, serialDescriptor);
        }
        boolean mo16156n3 = mo15800a.mo16156n(serialDescriptor, 2);
        String str2 = c2182n6.f7949c;
        if (mo16156n3 || str2 != null) {
            mo15800a.mo16150F(serialDescriptor, 2, C11589d0.f49223a, str2);
        }
        boolean mo16156n4 = mo15800a.mo16156n(serialDescriptor, 3);
        Integer num = c2182n6.f7950d;
        if (mo16156n4 || num != null) {
            mo15800a.mo16150F(serialDescriptor, 3, C11561E.f49173a, num);
        }
        boolean mo16156n5 = mo15800a.mo16156n(serialDescriptor, 4);
        String str3 = c2182n6.f7951e;
        if (mo16156n5 || str3 != null) {
            mo15800a.mo16150F(serialDescriptor, 4, C11589d0.f49223a, str3);
        }
        boolean mo16156n6 = mo15800a.mo16156n(serialDescriptor, 5);
        int i9 = c2182n6.f7952f;
        if (mo16156n6 || i9 != 0) {
            mo15800a.mo16158r(5, i9, serialDescriptor);
        }
        boolean mo16156n7 = mo15800a.mo16156n(serialDescriptor, 6);
        String str4 = c2182n6.f7953g;
        if (mo16156n7 || str4 != null) {
            mo15800a.mo16150F(serialDescriptor, 6, C11589d0.f49223a, str4);
        }
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
