package p320k5;

import fr.acinq.secp256k1.Secp256k1CFunctions;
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
import p414v7.C11567K;
import p414v7.C11574S;
import p414v7.C11589d0;
import p414v7.InterfaceC11625z;

/* renamed from: k5.Q6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9145Q6 implements InterfaceC11625z {
    public static final int $stable;
    public static final C9145Q6 INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C9145Q6 c9145q6 = new C9145Q6();
        INSTANCE = c9145q6;
        $stable = 8;
        C11574S c11574s = new C11574S("com.frogmode.skeleton.OfflinePart", c9145q6, 11);
        c11574s.m18855m("kind", false);
        c11574s.m18855m("uri", false);
        c11574s.m18855m("type", true);
        c11574s.m18855m("headers", true);
        c11574s.m18855m("fromMs", true);
        c11574s.m18855m("untilMs", true);
        c11574s.m18855m("language", true);
        c11574s.m18855m("label", true);
        c11574s.m18855m("bytes", true);
        c11574s.m18855m("artist", true);
        c11574s.m18855m("credits", true);
        descriptor = c11574s;
    }

    private C9145Q6() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        InterfaceC0908g[] interfaceC0908gArr = C9162S6.f38516l;
        C11589d0 c11589d0 = C11589d0.f49223a;
        C11567K c11567k = C11567K.f49184a;
        return new KSerializer[]{c11589d0, c11589d0, c11589d0, interfaceC0908gArr[3].getValue(), c11567k, AbstractC10108l.m16126e0(c11567k), c11589d0, c11589d0, c11567k, c11589d0, c11589d0};
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final C9162S6 deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        InterfaceC0908g[] interfaceC0908gArr = C9162S6.f38516l;
        Long l8 = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        Map map = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        long j8 = 0;
        long j9 = 0;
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
                    map = (Map) mo15789a.mo16095u(serialDescriptor, 3, (KSerializer) interfaceC0908gArr[3].getValue(), map);
                    i8 |= 8;
                    break;
                case 4:
                    j8 = mo15789a.mo16091o(serialDescriptor, 4);
                    i8 |= 16;
                    break;
                case 5:
                    l8 = (Long) mo15789a.mo16093q(serialDescriptor, 5, C11567K.f49184a, l8);
                    i8 |= 32;
                    break;
                case 6:
                    str4 = mo15789a.mo16089i(serialDescriptor, 6);
                    i8 |= 64;
                    break;
                case 7:
                    str5 = mo15789a.mo16089i(serialDescriptor, 7);
                    i8 |= 128;
                    break;
                case 8:
                    j9 = mo15789a.mo16091o(serialDescriptor, 8);
                    i8 |= 256;
                    break;
                case 9:
                    str6 = mo15789a.mo16089i(serialDescriptor, 9);
                    i8 |= Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
                    break;
                case 10:
                    str7 = mo15789a.mo16089i(serialDescriptor, 10);
                    i8 |= 1024;
                    break;
                default:
                    throw new C10809e(mo18536n);
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C9162S6(i8, str, str2, str3, map, j8, l8, str4, str5, j9, str6, str7);
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C9162S6 c9162s6) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c9162s6, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        mo15800a.mo16149E(serialDescriptor, 0, c9162s6.f38517a);
        mo15800a.mo16149E(serialDescriptor, 1, c9162s6.f38518b);
        boolean mo16156n = mo15800a.mo16156n(serialDescriptor, 2);
        String str = c9162s6.f38519c;
        if (mo16156n || !AbstractC5444k.m9023c(str, "")) {
            mo15800a.mo16149E(serialDescriptor, 2, str);
        }
        boolean mo16156n2 = mo15800a.mo16156n(serialDescriptor, 3);
        Map map = c9162s6.f38520d;
        if (mo16156n2 || !AbstractC5444k.m9023c(map, C1119A.f3913m)) {
            mo15800a.mo16154i(serialDescriptor, 3, (KSerializer) C9162S6.f38516l[3].getValue(), map);
        }
        boolean mo16156n3 = mo15800a.mo16156n(serialDescriptor, 4);
        long j8 = c9162s6.f38521e;
        if (mo16156n3 || j8 != 0) {
            mo15800a.mo16147B(serialDescriptor, 4, j8);
        }
        boolean mo16156n4 = mo15800a.mo16156n(serialDescriptor, 5);
        Long l8 = c9162s6.f38522f;
        if (mo16156n4 || l8 != null) {
            mo15800a.mo16150F(serialDescriptor, 5, C11567K.f49184a, l8);
        }
        boolean mo16156n5 = mo15800a.mo16156n(serialDescriptor, 6);
        String str2 = c9162s6.f38523g;
        if (mo16156n5 || !AbstractC5444k.m9023c(str2, "")) {
            mo15800a.mo16149E(serialDescriptor, 6, str2);
        }
        boolean mo16156n6 = mo15800a.mo16156n(serialDescriptor, 7);
        String str3 = c9162s6.f38524h;
        if (mo16156n6 || !AbstractC5444k.m9023c(str3, "")) {
            mo15800a.mo16149E(serialDescriptor, 7, str3);
        }
        boolean mo16156n7 = mo15800a.mo16156n(serialDescriptor, 8);
        long j9 = c9162s6.f38525i;
        if (mo16156n7 || j9 != 0) {
            mo15800a.mo16147B(serialDescriptor, 8, j9);
        }
        boolean mo16156n8 = mo15800a.mo16156n(serialDescriptor, 9);
        String str4 = c9162s6.f38526j;
        if (mo16156n8 || !AbstractC5444k.m9023c(str4, "")) {
            mo15800a.mo16149E(serialDescriptor, 9, str4);
        }
        boolean mo16156n9 = mo15800a.mo16156n(serialDescriptor, 10);
        String str5 = c9162s6.f38527k;
        if (mo16156n9 || !AbstractC5444k.m9023c(str5, "")) {
            mo15800a.mo16149E(serialDescriptor, 10, str5);
        }
        mo15800a.mo16153b(serialDescriptor);
    }
}
