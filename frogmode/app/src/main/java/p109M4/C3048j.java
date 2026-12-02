package p109M4;

import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.Map;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.chromium.net.UrlRequest;
import p041E6.InterfaceC0908g;
import p050F6.C1119A;
import p195W6.AbstractC5444k;
import p333m0.AbstractC10108l;
import p383r7.C10809e;
import p406u7.InterfaceC11321a;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11572P;
import p414v7.C11561E;
import p414v7.C11567K;
import p414v7.C11574S;
import p414v7.C11589d0;
import p414v7.InterfaceC11625z;
import p442z0.AbstractC12295c;

/* renamed from: M4.j */
/* loaded from: classes.dex */
public final /* synthetic */ class C3048j implements InterfaceC11625z {
    public static final int $stable;
    public static final C3048j INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C3048j c3048j = new C3048j();
        INSTANCE = c3048j;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.diagnostics.DiagnosticEvent", c3048j, 16);
        c11574s.m18855m("schemaVersion", true);
        c11574s.m18855m("timestampUtc", false);
        c11574s.m18855m("elapsedRealtimeMs", false);
        c11574s.m18855m("processUptimeMs", false);
        c11574s.m18855m("sessionId", false);
        c11574s.m18855m("sequence", false);
        c11574s.m18855m("process", false);
        c11574s.m18855m("pid", false);
        c11574s.m18855m("thread", false);
        c11574s.m18855m("threadId", false);
        c11574s.m18855m("level", false);
        c11574s.m18855m("category", false);
        c11574s.m18855m("name", false);
        c11574s.m18855m("message", true);
        c11574s.m18855m("attributes", true);
        c11574s.m18855m("exception", true);
        descriptor = c11574s;
    }

    private C3048j() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        InterfaceC0908g[] interfaceC0908gArr = C3052l.f10985q;
        C11561E c11561e = C11561E.f49173a;
        C11589d0 c11589d0 = C11589d0.f49223a;
        C11567K c11567k = C11567K.f49184a;
        return new KSerializer[]{c11561e, c11589d0, c11567k, c11567k, c11589d0, c11567k, c11589d0, c11561e, c11589d0, c11567k, c11589d0, c11589d0, c11589d0, AbstractC10108l.m16126e0(c11589d0), interfaceC0908gArr[14].getValue(), AbstractC10108l.m16126e0(C3056n.INSTANCE)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C3052l deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        InterfaceC0908g[] interfaceC0908gArr = C3052l.f10985q;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        long j8 = 0;
        long j9 = 0;
        long j10 = 0;
        long j11 = 0;
        boolean z8 = true;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        Map map = null;
        C3060p c3060p = null;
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
                    str2 = mo15789a.mo16089i(serialDescriptor, 1);
                    i8 |= 2;
                    break;
                case 2:
                    j8 = mo15789a.mo16091o(serialDescriptor, 2);
                    i8 |= 4;
                    break;
                case 3:
                    j9 = mo15789a.mo16091o(serialDescriptor, 3);
                    i8 |= 8;
                    break;
                case 4:
                    str3 = mo15789a.mo16089i(serialDescriptor, 4);
                    i8 |= 16;
                    break;
                case 5:
                    j10 = mo15789a.mo16091o(serialDescriptor, 5);
                    i8 |= 32;
                    break;
                case 6:
                    str4 = mo15789a.mo16089i(serialDescriptor, 6);
                    i8 |= 64;
                    break;
                case 7:
                    i10 = mo15789a.mo16096w(serialDescriptor, 7);
                    i8 |= 128;
                    break;
                case 8:
                    str5 = mo15789a.mo16089i(serialDescriptor, 8);
                    i8 |= 256;
                    break;
                case 9:
                    j11 = mo15789a.mo16091o(serialDescriptor, 9);
                    i8 |= Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
                    break;
                case 10:
                    str6 = mo15789a.mo16089i(serialDescriptor, 10);
                    i8 |= 1024;
                    break;
                case 11:
                    str7 = mo15789a.mo16089i(serialDescriptor, 11);
                    i8 |= 2048;
                    break;
                case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                    str8 = mo15789a.mo16089i(serialDescriptor, 12);
                    i8 |= 4096;
                    break;
                case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                    str = (String) mo15789a.mo16093q(serialDescriptor, 13, C11589d0.f49223a, str);
                    i8 |= 8192;
                    break;
                case UrlRequest.Status.READING_RESPONSE /* 14 */:
                    map = (Map) mo15789a.mo16095u(serialDescriptor, 14, (KSerializer) interfaceC0908gArr[14].getValue(), map);
                    i8 |= 16384;
                    break;
                case AbstractC12295c.f51960e /* 15 */:
                    c3060p = (C3060p) mo15789a.mo16093q(serialDescriptor, 15, C3056n.INSTANCE, c3060p);
                    i8 |= 32768;
                    break;
                default:
                    throw new C10809e(mo18536n);
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C3052l(i8, i9, str2, j8, j9, str3, j10, str4, i10, str5, j11, str6, str7, str8, str, map, c3060p);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C3052l c3052l) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c3052l, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        C3050k c3050k = C3052l.Companion;
        boolean mo16156n = mo15800a.mo16156n(serialDescriptor, 0);
        int i8 = c3052l.f10986a;
        if (mo16156n || i8 != 1) {
            mo15800a.mo16158r(0, i8, serialDescriptor);
        }
        mo15800a.mo16149E(serialDescriptor, 1, c3052l.f10987b);
        mo15800a.mo16147B(serialDescriptor, 2, c3052l.f10988c);
        mo15800a.mo16147B(serialDescriptor, 3, c3052l.f10989d);
        mo15800a.mo16149E(serialDescriptor, 4, c3052l.f10990e);
        mo15800a.mo16147B(serialDescriptor, 5, c3052l.f10991f);
        mo15800a.mo16149E(serialDescriptor, 6, c3052l.f10992g);
        mo15800a.mo16158r(7, c3052l.f10993h, serialDescriptor);
        mo15800a.mo16149E(serialDescriptor, 8, c3052l.f10994i);
        mo15800a.mo16147B(serialDescriptor, 9, c3052l.f10995j);
        mo15800a.mo16149E(serialDescriptor, 10, c3052l.f10996k);
        mo15800a.mo16149E(serialDescriptor, 11, c3052l.f10997l);
        mo15800a.mo16149E(serialDescriptor, 12, c3052l.f10998m);
        boolean mo16156n2 = mo15800a.mo16156n(serialDescriptor, 13);
        String str = c3052l.f10999n;
        if (mo16156n2 || str != null) {
            mo15800a.mo16150F(serialDescriptor, 13, C11589d0.f49223a, str);
        }
        boolean mo16156n3 = mo15800a.mo16156n(serialDescriptor, 14);
        Map map = c3052l.f11000o;
        if (mo16156n3 || !AbstractC5444k.m9023c(map, C1119A.f3913m)) {
            mo15800a.mo16154i(serialDescriptor, 14, (KSerializer) C3052l.f10985q[14].getValue(), map);
        }
        boolean mo16156n4 = mo15800a.mo16156n(serialDescriptor, 15);
        C3060p c3060p = c3052l.f11001p;
        if (mo16156n4 || c3060p != null) {
            mo15800a.mo16150F(serialDescriptor, 15, C3056n.INSTANCE, c3060p);
        }
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
