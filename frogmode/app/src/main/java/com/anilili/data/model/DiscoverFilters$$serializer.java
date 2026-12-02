package com.anilili.data.model;

import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.Set;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.chromium.net.UrlRequest;
import p041E6.InterfaceC0904c;
import p041E6.InterfaceC0908g;
import p195W6.AbstractC5444k;
import p333m0.AbstractC10108l;
import p383r7.C10809e;
import p406u7.InterfaceC11321a;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11572P;
import p414v7.AbstractC11581Z;
import p414v7.C11561E;
import p414v7.C11574S;
import p414v7.C11589d0;
import p414v7.C11594g;
import p414v7.InterfaceC11625z;
import p442z0.AbstractC12295c;

@InterfaceC0904c
/* loaded from: classes3.dex */
public /* synthetic */ class DiscoverFilters$$serializer implements InterfaceC11625z {
    public static final int $stable;
    public static final DiscoverFilters$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        DiscoverFilters$$serializer discoverFilters$$serializer = new DiscoverFilters$$serializer();
        INSTANCE = discoverFilters$$serializer;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.model.DiscoverFilters", discoverFilters$$serializer, 21);
        c11574s.m18855m("query", true);
        c11574s.m18855m("genres", true);
        c11574s.m18855m("tags", true);
        c11574s.m18855m("excludedGenres", true);
        c11574s.m18855m("excludedTags", true);
        c11574s.m18855m("studioId", true);
        c11574s.m18855m("studioName", true);
        c11574s.m18855m("year", true);
        c11574s.m18855m("season", true);
        c11574s.m18855m("yearFrom", true);
        c11574s.m18855m("yearTo", true);
        c11574s.m18855m("status", true);
        c11574s.m18855m("format", true);
        c11574s.m18855m("country", true);
        c11574s.m18855m("source", true);
        c11574s.m18855m("episodesMin", true);
        c11574s.m18855m("episodesMax", true);
        c11574s.m18855m("minimumScore", true);
        c11574s.m18855m("dubbedOnly", true);
        c11574s.m18855m("hideWatched", true);
        c11574s.m18855m("sort", true);
        descriptor = c11574s;
    }

    private DiscoverFilters$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        InterfaceC0908g[] interfaceC0908gArr;
        interfaceC0908gArr = DiscoverFilters.$childSerializers;
        C11589d0 c11589d0 = C11589d0.f49223a;
        C11561E c11561e = C11561E.f49173a;
        return new KSerializer[]{c11589d0, interfaceC0908gArr[1].getValue(), interfaceC0908gArr[2].getValue(), interfaceC0908gArr[3].getValue(), interfaceC0908gArr[4].getValue(), AbstractC10108l.m16126e0(c11561e), AbstractC10108l.m16126e0(c11589d0), AbstractC10108l.m16126e0(c11561e), AbstractC10108l.m16126e0(c11589d0), AbstractC10108l.m16126e0(c11561e), AbstractC10108l.m16126e0(c11561e), AbstractC10108l.m16126e0(c11589d0), AbstractC10108l.m16126e0(c11589d0), AbstractC10108l.m16126e0(c11589d0), AbstractC10108l.m16126e0(c11589d0), AbstractC10108l.m16126e0(c11561e), AbstractC10108l.m16126e0(c11561e), AbstractC10108l.m16126e0(c11561e), C11594g.f49231a, interfaceC0908gArr[19].getValue(), c11589d0};
    }

    @Override // kotlinx.serialization.KSerializer
    public final DiscoverFilters deserialize(Decoder decoder) {
        InterfaceC0908g[] interfaceC0908gArr;
        int i8;
        String str;
        Integer num;
        boolean z8;
        Integer num2;
        String str2;
        Integer num3;
        int i9;
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        interfaceC0908gArr = DiscoverFilters.$childSerializers;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        Integer num4 = null;
        Integer num5 = null;
        String str7 = null;
        Integer num6 = null;
        Integer num7 = null;
        Integer num8 = null;
        WatchedFilter watchedFilter = null;
        String str8 = null;
        Integer num9 = null;
        String str9 = null;
        Set set = null;
        Set set2 = null;
        Set set3 = null;
        Set set4 = null;
        Integer num10 = null;
        String str10 = null;
        int i10 = 0;
        char c6 = 1;
        boolean z9 = true;
        boolean z10 = false;
        while (z9) {
            String str11 = str8;
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            switch (mo18536n) {
                case -1:
                    num6 = num6;
                    str8 = str11;
                    str4 = str4;
                    z9 = false;
                case 0:
                    str = str4;
                    num = num9;
                    z8 = z9;
                    num2 = num6;
                    str9 = mo15789a.mo16089i(serialDescriptor, 0);
                    i10 |= 1;
                    num6 = num2;
                    str8 = str11;
                    str4 = str;
                    num9 = num;
                    z9 = z8;
                    c6 = 1;
                case 1:
                    str = str4;
                    num = num9;
                    KSerializer kSerializer = (KSerializer) interfaceC0908gArr[c6].getValue();
                    z8 = z9;
                    num2 = num6;
                    set = (Set) mo15789a.mo16095u(serialDescriptor, 1, kSerializer, set);
                    i10 |= 2;
                    num6 = num2;
                    str8 = str11;
                    str4 = str;
                    num9 = num;
                    z9 = z8;
                    c6 = 1;
                case 2:
                    str2 = str4;
                    num3 = num9;
                    set2 = (Set) mo15789a.mo16095u(serialDescriptor, 2, (KSerializer) interfaceC0908gArr[2].getValue(), set2);
                    i10 |= 4;
                    str8 = str11;
                    str4 = str2;
                    num9 = num3;
                case 3:
                    str2 = str4;
                    num3 = num9;
                    set3 = (Set) mo15789a.mo16095u(serialDescriptor, 3, (KSerializer) interfaceC0908gArr[3].getValue(), set3);
                    i10 |= 8;
                    str8 = str11;
                    str4 = str2;
                    num9 = num3;
                case 4:
                    str2 = str4;
                    num3 = num9;
                    set4 = (Set) mo15789a.mo16095u(serialDescriptor, 4, (KSerializer) interfaceC0908gArr[4].getValue(), set4);
                    i10 |= 16;
                    str8 = str11;
                    str4 = str2;
                    num9 = num3;
                case 5:
                    str2 = str4;
                    num3 = num9;
                    num10 = (Integer) mo15789a.mo16093q(serialDescriptor, 5, C11561E.f49173a, num10);
                    i10 |= 32;
                    str8 = str11;
                    str4 = str2;
                    num9 = num3;
                case 6:
                    str2 = str4;
                    num3 = num9;
                    str8 = (String) mo15789a.mo16093q(serialDescriptor, 6, C11589d0.f49223a, str11);
                    i10 |= 64;
                    str4 = str2;
                    num9 = num3;
                case 7:
                    num9 = (Integer) mo15789a.mo16093q(serialDescriptor, 7, C11561E.f49173a, num9);
                    i10 |= 128;
                    str8 = str11;
                    str4 = str4;
                case 8:
                    num3 = num9;
                    str3 = (String) mo15789a.mo16093q(serialDescriptor, 8, C11589d0.f49223a, str3);
                    i10 |= 256;
                    str8 = str11;
                    num9 = num3;
                case 9:
                    num3 = num9;
                    num4 = (Integer) mo15789a.mo16093q(serialDescriptor, 9, C11561E.f49173a, num4);
                    i10 |= Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
                    str8 = str11;
                    num9 = num3;
                case 10:
                    num3 = num9;
                    num5 = (Integer) mo15789a.mo16093q(serialDescriptor, 10, C11561E.f49173a, num5);
                    i10 |= 1024;
                    str8 = str11;
                    num9 = num3;
                case 11:
                    num3 = num9;
                    str6 = (String) mo15789a.mo16093q(serialDescriptor, 11, C11589d0.f49223a, str6);
                    i10 |= 2048;
                    str8 = str11;
                    num9 = num3;
                case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                    num3 = num9;
                    str5 = (String) mo15789a.mo16093q(serialDescriptor, 12, C11589d0.f49223a, str5);
                    i10 |= 4096;
                    str8 = str11;
                    num9 = num3;
                case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                    num3 = num9;
                    str4 = (String) mo15789a.mo16093q(serialDescriptor, 13, C11589d0.f49223a, str4);
                    i10 |= 8192;
                    str8 = str11;
                    num9 = num3;
                case UrlRequest.Status.READING_RESPONSE /* 14 */:
                    num3 = num9;
                    str7 = (String) mo15789a.mo16093q(serialDescriptor, 14, C11589d0.f49223a, str7);
                    i10 |= 16384;
                    str8 = str11;
                    num9 = num3;
                case AbstractC12295c.f51960e /* 15 */:
                    num3 = num9;
                    num6 = (Integer) mo15789a.mo16093q(serialDescriptor, 15, C11561E.f49173a, num6);
                    i9 = 32768;
                    i10 |= i9;
                    str8 = str11;
                    num9 = num3;
                case 16:
                    num3 = num9;
                    num7 = (Integer) mo15789a.mo16093q(serialDescriptor, 16, C11561E.f49173a, num7);
                    i9 = 65536;
                    i10 |= i9;
                    str8 = str11;
                    num9 = num3;
                case 17:
                    num3 = num9;
                    num8 = (Integer) mo15789a.mo16093q(serialDescriptor, 17, C11561E.f49173a, num8);
                    i9 = 131072;
                    i10 |= i9;
                    str8 = str11;
                    num9 = num3;
                case 18:
                    z10 = mo15789a.mo16088f(serialDescriptor, 18);
                    i8 = 262144;
                    i10 |= i8;
                    str8 = str11;
                case 19:
                    num3 = num9;
                    watchedFilter = (WatchedFilter) mo15789a.mo16095u(serialDescriptor, 19, (KSerializer) interfaceC0908gArr[19].getValue(), watchedFilter);
                    i9 = 524288;
                    i10 |= i9;
                    str8 = str11;
                    num9 = num3;
                case 20:
                    str10 = mo15789a.mo16089i(serialDescriptor, 20);
                    i8 = 1048576;
                    i10 |= i8;
                    str8 = str11;
                default:
                    throw new C10809e(mo18536n);
            }
        }
        String str12 = str4;
        Integer num11 = num6;
        mo15789a.mo16087b(serialDescriptor);
        WatchedFilter watchedFilter2 = watchedFilter;
        Set set5 = set4;
        String str13 = str7;
        return new DiscoverFilters(i10, str9, set, set2, set3, set5, num10, str8, num9, str3, num4, num5, str6, str5, str12, str13, num11, num7, num8, z10, watchedFilter2, str10, (AbstractC11581Z) null);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, DiscoverFilters discoverFilters) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(discoverFilters, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        DiscoverFilters.write$Self$app_mobileRelease(discoverFilters, mo15800a, serialDescriptor);
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
