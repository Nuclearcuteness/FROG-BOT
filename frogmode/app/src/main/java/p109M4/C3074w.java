package p109M4;

import java.util.Map;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p041E6.InterfaceC0908g;
import p195W6.AbstractC5444k;
import p383r7.C10809e;
import p406u7.InterfaceC11321a;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11572P;
import p414v7.C11561E;
import p414v7.C11574S;
import p414v7.C11589d0;
import p414v7.InterfaceC11625z;

/* renamed from: M4.w */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3074w implements InterfaceC11625z {
    public static final int $stable;
    public static final C3074w INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C3074w c3074w = new C3074w();
        INSTANCE = c3074w;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.diagnostics.DiagnosticManifest", c3074w, 9);
        c11574s.m18855m("schemaVersion", true);
        c11574s.m18855m("generatedUtc", false);
        c11574s.m18855m("appVersion", false);
        c11574s.m18855m("versionCode", false);
        c11574s.m18855m("buildType", false);
        c11574s.m18855m("buildSha", false);
        c11574s.m18855m("packageName", false);
        c11574s.m18855m("device", false);
        c11574s.m18855m("diagnostics", false);
        descriptor = c11574s;
    }

    private C3074w() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        InterfaceC0908g[] interfaceC0908gArr = C3078y.f11075j;
        C11561E c11561e = C11561E.f49173a;
        C11589d0 c11589d0 = C11589d0.f49223a;
        return new KSerializer[]{c11561e, c11589d0, c11589d0, c11561e, c11589d0, c11589d0, c11589d0, interfaceC0908gArr[7].getValue(), interfaceC0908gArr[8].getValue()};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C3078y deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        InterfaceC0908g[] interfaceC0908gArr = C3078y.f11075j;
        Map map = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        Map map2 = null;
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
                    i9 = mo15789a.mo16096w(serialDescriptor, 0);
                    i8 |= 1;
                    break;
                case 1:
                    str = mo15789a.mo16089i(serialDescriptor, 1);
                    i8 |= 2;
                    break;
                case 2:
                    str2 = mo15789a.mo16089i(serialDescriptor, 2);
                    i8 |= 4;
                    break;
                case 3:
                    i10 = mo15789a.mo16096w(serialDescriptor, 3);
                    i8 |= 8;
                    break;
                case 4:
                    str3 = mo15789a.mo16089i(serialDescriptor, 4);
                    i8 |= 16;
                    break;
                case 5:
                    str4 = mo15789a.mo16089i(serialDescriptor, 5);
                    i8 |= 32;
                    break;
                case 6:
                    str5 = mo15789a.mo16089i(serialDescriptor, 6);
                    i8 |= 64;
                    break;
                case 7:
                    map2 = (Map) mo15789a.mo16095u(serialDescriptor, 7, (KSerializer) interfaceC0908gArr[7].getValue(), map2);
                    i8 |= 128;
                    break;
                case 8:
                    map = (Map) mo15789a.mo16095u(serialDescriptor, 8, (KSerializer) interfaceC0908gArr[8].getValue(), map);
                    i8 |= 256;
                    break;
                default:
                    throw new C10809e(mo18536n);
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C3078y(i8, i9, str, str2, i10, str3, str4, str5, map2, map);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C3078y c3078y) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c3078y, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        C3076x c3076x = C3078y.Companion;
        boolean mo16156n = mo15800a.mo16156n(serialDescriptor, 0);
        int i8 = c3078y.f11076a;
        if (mo16156n || i8 != 1) {
            mo15800a.mo16158r(0, i8, serialDescriptor);
        }
        mo15800a.mo16149E(serialDescriptor, 1, c3078y.f11077b);
        mo15800a.mo16149E(serialDescriptor, 2, c3078y.f11078c);
        mo15800a.mo16158r(3, c3078y.f11079d, serialDescriptor);
        mo15800a.mo16149E(serialDescriptor, 4, c3078y.f11080e);
        mo15800a.mo16149E(serialDescriptor, 5, c3078y.f11081f);
        mo15800a.mo16149E(serialDescriptor, 6, c3078y.f11082g);
        InterfaceC0908g[] interfaceC0908gArr = C3078y.f11075j;
        mo15800a.mo16154i(serialDescriptor, 7, (KSerializer) interfaceC0908gArr[7].getValue(), c3078y.f11083h);
        mo15800a.mo16154i(serialDescriptor, 8, (KSerializer) interfaceC0908gArr[8].getValue(), c3078y.f11084i);
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
