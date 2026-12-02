package p125O4;

import java.util.Map;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p041E6.InterfaceC0908g;
import p050F6.C1119A;
import p195W6.AbstractC5444k;
import p333m0.AbstractC10108l;
import p383r7.C10809e;
import p406u7.InterfaceC11321a;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11572P;
import p414v7.C11574S;
import p414v7.C11589d0;
import p414v7.InterfaceC11625z;

/* renamed from: O4.k0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3404k0 implements InterfaceC11625z {
    public static final int $stable;
    public static final C3404k0 INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C3404k0 c3404k0 = new C3404k0();
        INSTANCE = c3404k0;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.playback.EpisodeDownloadSubtitle", c3404k0, 7);
        c11574s.m18855m("url", false);
        c11574s.m18855m("label", false);
        c11574s.m18855m("language", false);
        c11574s.m18855m("fileName", true);
        c11574s.m18855m("referer", true);
        c11574s.m18855m("headers", true);
        c11574s.m18855m("mimeType", true);
        descriptor = c11574s;
    }

    private C3404k0() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        InterfaceC0908g[] interfaceC0908gArr = C3414m0.f12321h;
        C11589d0 c11589d0 = C11589d0.f49223a;
        return new KSerializer[]{c11589d0, c11589d0, c11589d0, AbstractC10108l.m16126e0(c11589d0), AbstractC10108l.m16126e0(c11589d0), interfaceC0908gArr[5].getValue(), AbstractC10108l.m16126e0(c11589d0)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C3414m0 deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        InterfaceC0908g[] interfaceC0908gArr = C3414m0.f12321h;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        Map map = null;
        String str6 = null;
        boolean z8 = true;
        int i8 = 0;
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
                    str4 = (String) mo15789a.mo16093q(serialDescriptor, 3, C11589d0.f49223a, str4);
                    i8 |= 8;
                    break;
                case 4:
                    str5 = (String) mo15789a.mo16093q(serialDescriptor, 4, C11589d0.f49223a, str5);
                    i8 |= 16;
                    break;
                case 5:
                    map = (Map) mo15789a.mo16095u(serialDescriptor, 5, (KSerializer) interfaceC0908gArr[5].getValue(), map);
                    i8 |= 32;
                    break;
                case 6:
                    str6 = (String) mo15789a.mo16093q(serialDescriptor, 6, C11589d0.f49223a, str6);
                    i8 |= 64;
                    break;
                default:
                    throw new C10809e(mo18536n);
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C3414m0(i8, str, str2, str3, str4, str5, map, str6);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C3414m0 c3414m0) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c3414m0, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        mo15800a.mo16149E(serialDescriptor, 0, c3414m0.f12322a);
        mo15800a.mo16149E(serialDescriptor, 1, c3414m0.f12323b);
        mo15800a.mo16149E(serialDescriptor, 2, c3414m0.f12324c);
        boolean mo16156n = mo15800a.mo16156n(serialDescriptor, 3);
        String str = c3414m0.f12325d;
        if (mo16156n || str != null) {
            mo15800a.mo16150F(serialDescriptor, 3, C11589d0.f49223a, str);
        }
        boolean mo16156n2 = mo15800a.mo16156n(serialDescriptor, 4);
        String str2 = c3414m0.f12326e;
        if (mo16156n2 || str2 != null) {
            mo15800a.mo16150F(serialDescriptor, 4, C11589d0.f49223a, str2);
        }
        boolean mo16156n3 = mo15800a.mo16156n(serialDescriptor, 5);
        Map map = c3414m0.f12327f;
        if (mo16156n3 || !AbstractC5444k.m9023c(map, C1119A.f3913m)) {
            mo15800a.mo16154i(serialDescriptor, 5, (KSerializer) C3414m0.f12321h[5].getValue(), map);
        }
        boolean mo16156n4 = mo15800a.mo16156n(serialDescriptor, 6);
        String str3 = c3414m0.f12328g;
        if (mo16156n4 || str3 != null) {
            mo15800a.mo16150F(serialDescriptor, 6, C11589d0.f49223a, str3);
        }
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
