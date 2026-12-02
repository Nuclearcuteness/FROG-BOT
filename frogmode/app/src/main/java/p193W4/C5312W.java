package p193W4;

import fr.acinq.secp256k1.Secp256k1CFunctions;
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
import p414v7.C11567K;
import p414v7.C11574S;
import p414v7.C11589d0;
import p414v7.C11594g;
import p414v7.InterfaceC11625z;

/* renamed from: W4.W */
/* loaded from: classes3.dex */
public final /* synthetic */ class C5312W implements InterfaceC11625z {
    public static final int $stable;
    public static final C5312W INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C5312W c5312w = new C5312W();
        INSTANCE = c5312w;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.ui.manga.MangaRelease", c5312w, 10);
        c11574s.m18855m("title", false);
        c11574s.m18855m("cover", false);
        c11574s.m18855m("publisherUrl", false);
        c11574s.m18855m("source", false);
        c11574s.m18855m("date", false);
        c11574s.m18855m("chapter", false);
        c11574s.m18855m("upcoming", false);
        c11574s.m18855m("note", true);
        c11574s.m18855m("releaseAt", true);
        c11574s.m18855m("lookupTitle", true);
        descriptor = c11574s;
    }

    private C5312W() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        KSerializer m16126e0 = AbstractC10108l.m16126e0(C11567K.f49184a);
        C11589d0 c11589d0 = C11589d0.f49223a;
        return new KSerializer[]{c11589d0, c11589d0, c11589d0, c11589d0, c11589d0, c11589d0, C11594g.f49231a, c11589d0, m16126e0, c11589d0};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C5318Y deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        Long l8 = null;
        String str8 = null;
        boolean z8 = true;
        int i8 = 0;
        boolean z9 = false;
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
                    str2 = mo15789a.mo16089i(serialDescriptor, 1);
                    i8 |= 2;
                    break;
                case 2:
                    str3 = mo15789a.mo16089i(serialDescriptor, 2);
                    i8 |= 4;
                    break;
                case 3:
                    str4 = mo15789a.mo16089i(serialDescriptor, 3);
                    i8 |= 8;
                    break;
                case 4:
                    str5 = mo15789a.mo16089i(serialDescriptor, 4);
                    i8 |= 16;
                    break;
                case 5:
                    str6 = mo15789a.mo16089i(serialDescriptor, 5);
                    i8 |= 32;
                    break;
                case 6:
                    z9 = mo15789a.mo16088f(serialDescriptor, 6);
                    i8 |= 64;
                    break;
                case 7:
                    str7 = mo15789a.mo16089i(serialDescriptor, 7);
                    i8 |= 128;
                    break;
                case 8:
                    l8 = (Long) mo15789a.mo16093q(serialDescriptor, 8, C11567K.f49184a, l8);
                    i8 |= 256;
                    break;
                case 9:
                    str8 = mo15789a.mo16089i(serialDescriptor, 9);
                    i8 |= Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
                    break;
                default:
                    throw new C10809e(mo18536n);
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C5318Y(i8, str, str2, str3, str4, str5, str6, z9, str7, l8, str8);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C5318Y c5318y) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c5318y, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        mo15800a.mo16149E(serialDescriptor, 0, c5318y.f21511a);
        mo15800a.mo16149E(serialDescriptor, 1, c5318y.f21512b);
        mo15800a.mo16149E(serialDescriptor, 2, c5318y.f21513c);
        mo15800a.mo16149E(serialDescriptor, 3, c5318y.f21514d);
        mo15800a.mo16149E(serialDescriptor, 4, c5318y.f21515e);
        mo15800a.mo16149E(serialDescriptor, 5, c5318y.f21516f);
        mo15800a.mo16148C(serialDescriptor, 6, c5318y.f21517g);
        boolean mo16156n = mo15800a.mo16156n(serialDescriptor, 7);
        String str = c5318y.f21518h;
        if (mo16156n || !AbstractC5444k.m9023c(str, "")) {
            mo15800a.mo16149E(serialDescriptor, 7, str);
        }
        boolean mo16156n2 = mo15800a.mo16156n(serialDescriptor, 8);
        Long l8 = c5318y.f21519i;
        if (mo16156n2 || l8 != null) {
            mo15800a.mo16150F(serialDescriptor, 8, C11567K.f49184a, l8);
        }
        boolean mo16156n3 = mo15800a.mo16156n(serialDescriptor, 9);
        String str2 = c5318y.f21520j;
        if (mo16156n3 || !AbstractC5444k.m9023c(str2, "")) {
            mo15800a.mo16149E(serialDescriptor, 9, str2);
        }
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
