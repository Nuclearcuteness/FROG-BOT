package com.anilili.data.model;

import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.List;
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
/* loaded from: classes.dex */
public /* synthetic */ class Media$$serializer implements InterfaceC11625z {
    public static final int $stable;
    public static final Media$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        Media$$serializer media$$serializer = new Media$$serializer();
        INSTANCE = media$$serializer;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.model.Media", media$$serializer, 27);
        c11574s.m18855m("id", false);
        c11574s.m18855m("idMal", true);
        c11574s.m18855m("title", true);
        c11574s.m18855m("description", true);
        c11574s.m18855m("coverImage", true);
        c11574s.m18855m("bannerImage", true);
        c11574s.m18855m("format", true);
        c11574s.m18855m("season", true);
        c11574s.m18855m("seasonYear", true);
        c11574s.m18855m("episodes", true);
        c11574s.m18855m("duration", true);
        c11574s.m18855m("status", true);
        c11574s.m18855m("averageScore", true);
        c11574s.m18855m("meanScore", true);
        c11574s.m18855m("popularity", true);
        c11574s.m18855m("favourites", true);
        c11574s.m18855m("isAdult", true);
        c11574s.m18855m("countryOfOrigin", true);
        c11574s.m18855m("genres", true);
        c11574s.m18855m("tags", true);
        c11574s.m18855m("studios", true);
        c11574s.m18855m("nextAiringEpisode", true);
        c11574s.m18855m("startDate", true);
        c11574s.m18855m("endDate", true);
        c11574s.m18855m("trailer", true);
        c11574s.m18855m("relations", true);
        c11574s.m18855m("streamingEpisodes", true);
        descriptor = c11574s;
    }

    private Media$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        InterfaceC0908g[] interfaceC0908gArr;
        interfaceC0908gArr = Media.$childSerializers;
        C11561E c11561e = C11561E.f49173a;
        C11589d0 c11589d0 = C11589d0.f49223a;
        FuzzyDate$$serializer fuzzyDate$$serializer = FuzzyDate$$serializer.INSTANCE;
        return new KSerializer[]{c11561e, AbstractC10108l.m16126e0(c11561e), MediaTitle$$serializer.INSTANCE, AbstractC10108l.m16126e0(c11589d0), CoverImage$$serializer.INSTANCE, AbstractC10108l.m16126e0(c11589d0), AbstractC10108l.m16126e0(c11589d0), AbstractC10108l.m16126e0(c11589d0), AbstractC10108l.m16126e0(c11561e), AbstractC10108l.m16126e0(c11561e), AbstractC10108l.m16126e0(c11561e), AbstractC10108l.m16126e0(c11589d0), AbstractC10108l.m16126e0(c11561e), AbstractC10108l.m16126e0(c11561e), AbstractC10108l.m16126e0(c11561e), AbstractC10108l.m16126e0(c11561e), C11594g.f49231a, AbstractC10108l.m16126e0(c11589d0), interfaceC0908gArr[18].getValue(), interfaceC0908gArr[19].getValue(), StudioConnection$$serializer.INSTANCE, AbstractC10108l.m16126e0(NextAiringEpisode$$serializer.INSTANCE), AbstractC10108l.m16126e0(fuzzyDate$$serializer), AbstractC10108l.m16126e0(fuzzyDate$$serializer), AbstractC10108l.m16126e0(Trailer$$serializer.INSTANCE), MediaRelationConnection$$serializer.INSTANCE, interfaceC0908gArr[26].getValue()};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Media deserialize(Decoder decoder) {
        InterfaceC0908g[] interfaceC0908gArr;
        int i8;
        int i9;
        boolean z8;
        Integer num;
        FuzzyDate fuzzyDate;
        String str;
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        interfaceC0908gArr = Media.$childSerializers;
        FuzzyDate fuzzyDate2 = null;
        Integer num2 = null;
        Integer num3 = null;
        Trailer trailer = null;
        MediaRelationConnection mediaRelationConnection = null;
        List list = null;
        Integer num4 = null;
        String str2 = null;
        List list2 = null;
        List list3 = null;
        StudioConnection studioConnection = null;
        NextAiringEpisode nextAiringEpisode = null;
        FuzzyDate fuzzyDate3 = null;
        Integer num5 = null;
        MediaTitle mediaTitle = null;
        String str3 = null;
        CoverImage coverImage = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        Integer num6 = null;
        Integer num7 = null;
        Integer num8 = null;
        String str7 = null;
        Integer num9 = null;
        int i10 = 0;
        boolean z9 = true;
        int i11 = 0;
        boolean z10 = false;
        while (z9) {
            Integer num10 = num3;
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            switch (mo18536n) {
                case -1:
                    num4 = num4;
                    i10 = i10;
                    num3 = num10;
                    num2 = num2;
                    str6 = str6;
                    str5 = str5;
                    nextAiringEpisode = nextAiringEpisode;
                    fuzzyDate2 = fuzzyDate2;
                    z9 = false;
                case 0:
                    z8 = z9;
                    NextAiringEpisode nextAiringEpisode2 = nextAiringEpisode;
                    String str8 = str5;
                    Integer num11 = num4;
                    i11 = mo15789a.mo16096w(serialDescriptor, 0);
                    str6 = str6;
                    i10 |= 1;
                    num3 = num10;
                    num2 = num2;
                    fuzzyDate2 = fuzzyDate2;
                    num5 = num5;
                    num4 = num11;
                    str5 = str8;
                    nextAiringEpisode = nextAiringEpisode2;
                    z9 = z8;
                case 1:
                    z8 = z9;
                    NextAiringEpisode nextAiringEpisode3 = nextAiringEpisode;
                    num5 = (Integer) mo15789a.mo16093q(serialDescriptor, 1, C11561E.f49173a, num5);
                    str6 = str6;
                    num4 = num4;
                    num3 = num10;
                    fuzzyDate2 = fuzzyDate2;
                    i10 |= 2;
                    str5 = str5;
                    nextAiringEpisode = nextAiringEpisode3;
                    num2 = num2;
                    z9 = z8;
                case 2:
                    num = num2;
                    fuzzyDate = fuzzyDate2;
                    str = str6;
                    mediaTitle = (MediaTitle) mo15789a.mo16095u(serialDescriptor, 2, MediaTitle$$serializer.INSTANCE, mediaTitle);
                    i10 |= 4;
                    str6 = str;
                    num3 = num10;
                    num2 = num;
                    fuzzyDate2 = fuzzyDate;
                case 3:
                    num = num2;
                    fuzzyDate = fuzzyDate2;
                    str = str6;
                    str3 = (String) mo15789a.mo16093q(serialDescriptor, 3, C11589d0.f49223a, str3);
                    i10 |= 8;
                    str6 = str;
                    num3 = num10;
                    num2 = num;
                    fuzzyDate2 = fuzzyDate;
                case 4:
                    num = num2;
                    fuzzyDate = fuzzyDate2;
                    str = str6;
                    coverImage = (CoverImage) mo15789a.mo16095u(serialDescriptor, 4, CoverImage$$serializer.INSTANCE, coverImage);
                    i10 |= 16;
                    str6 = str;
                    num3 = num10;
                    num2 = num;
                    fuzzyDate2 = fuzzyDate;
                case 5:
                    num = num2;
                    fuzzyDate = fuzzyDate2;
                    str = str6;
                    str4 = (String) mo15789a.mo16093q(serialDescriptor, 5, C11589d0.f49223a, str4);
                    i10 |= 32;
                    str6 = str;
                    num3 = num10;
                    num2 = num;
                    fuzzyDate2 = fuzzyDate;
                case 6:
                    num = num2;
                    fuzzyDate = fuzzyDate2;
                    str = str6;
                    str5 = (String) mo15789a.mo16093q(serialDescriptor, 6, C11589d0.f49223a, str5);
                    i10 |= 64;
                    str6 = str;
                    num3 = num10;
                    num2 = num;
                    fuzzyDate2 = fuzzyDate;
                case 7:
                    num = num2;
                    fuzzyDate = fuzzyDate2;
                    str6 = (String) mo15789a.mo16093q(serialDescriptor, 7, C11589d0.f49223a, str6);
                    i10 |= 128;
                    num3 = num10;
                    num2 = num;
                    fuzzyDate2 = fuzzyDate;
                case 8:
                    num = num2;
                    fuzzyDate = fuzzyDate2;
                    num6 = (Integer) mo15789a.mo16093q(serialDescriptor, 8, C11561E.f49173a, num6);
                    i10 |= 256;
                    num3 = num10;
                    num2 = num;
                    fuzzyDate2 = fuzzyDate;
                case 9:
                    num = num2;
                    fuzzyDate = fuzzyDate2;
                    num7 = (Integer) mo15789a.mo16093q(serialDescriptor, 9, C11561E.f49173a, num7);
                    i10 |= Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
                    num3 = num10;
                    num2 = num;
                    fuzzyDate2 = fuzzyDate;
                case 10:
                    num = num2;
                    fuzzyDate = fuzzyDate2;
                    num8 = (Integer) mo15789a.mo16093q(serialDescriptor, 10, C11561E.f49173a, num8);
                    i10 |= 1024;
                    num3 = num10;
                    num2 = num;
                    fuzzyDate2 = fuzzyDate;
                case 11:
                    num = num2;
                    fuzzyDate = fuzzyDate2;
                    str7 = (String) mo15789a.mo16093q(serialDescriptor, 11, C11589d0.f49223a, str7);
                    i10 |= 2048;
                    num3 = num10;
                    num2 = num;
                    fuzzyDate2 = fuzzyDate;
                case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                    num = num2;
                    fuzzyDate = fuzzyDate2;
                    num9 = (Integer) mo15789a.mo16093q(serialDescriptor, 12, C11561E.f49173a, num9);
                    i10 |= 4096;
                    num3 = num10;
                    num2 = num;
                    fuzzyDate2 = fuzzyDate;
                case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                    num = num2;
                    fuzzyDate = fuzzyDate2;
                    num3 = (Integer) mo15789a.mo16093q(serialDescriptor, 13, C11561E.f49173a, num10);
                    i10 |= 8192;
                    num2 = num;
                    fuzzyDate2 = fuzzyDate;
                case UrlRequest.Status.READING_RESPONSE /* 14 */:
                    num2 = (Integer) mo15789a.mo16093q(serialDescriptor, 14, C11561E.f49173a, num2);
                    i10 |= 16384;
                    num3 = num10;
                case AbstractC12295c.f51960e /* 15 */:
                    i8 = i10;
                    num4 = (Integer) mo15789a.mo16093q(serialDescriptor, 15, C11561E.f49173a, num4);
                    i9 = 32768;
                    i10 = i8 | i9;
                    num3 = num10;
                case 16:
                    i8 = i10;
                    z10 = mo15789a.mo16088f(serialDescriptor, 16);
                    i9 = 65536;
                    i10 = i8 | i9;
                    num3 = num10;
                case 17:
                    i8 = i10;
                    str2 = (String) mo15789a.mo16093q(serialDescriptor, 17, C11589d0.f49223a, str2);
                    i9 = 131072;
                    i10 = i8 | i9;
                    num3 = num10;
                case 18:
                    i8 = i10;
                    list2 = (List) mo15789a.mo16095u(serialDescriptor, 18, (KSerializer) interfaceC0908gArr[18].getValue(), list2);
                    i9 = 262144;
                    i10 = i8 | i9;
                    num3 = num10;
                case 19:
                    i8 = i10;
                    list3 = (List) mo15789a.mo16095u(serialDescriptor, 19, (KSerializer) interfaceC0908gArr[19].getValue(), list3);
                    i9 = 524288;
                    i10 = i8 | i9;
                    num3 = num10;
                case 20:
                    i8 = i10;
                    studioConnection = (StudioConnection) mo15789a.mo16095u(serialDescriptor, 20, StudioConnection$$serializer.INSTANCE, studioConnection);
                    i9 = 1048576;
                    i10 = i8 | i9;
                    num3 = num10;
                case 21:
                    i8 = i10;
                    nextAiringEpisode = (NextAiringEpisode) mo15789a.mo16093q(serialDescriptor, 21, NextAiringEpisode$$serializer.INSTANCE, nextAiringEpisode);
                    i9 = 2097152;
                    i10 = i8 | i9;
                    num3 = num10;
                case 22:
                    i8 = i10;
                    fuzzyDate3 = (FuzzyDate) mo15789a.mo16093q(serialDescriptor, 22, FuzzyDate$$serializer.INSTANCE, fuzzyDate3);
                    i9 = 4194304;
                    i10 = i8 | i9;
                    num3 = num10;
                case 23:
                    i8 = i10;
                    fuzzyDate2 = (FuzzyDate) mo15789a.mo16093q(serialDescriptor, 23, FuzzyDate$$serializer.INSTANCE, fuzzyDate2);
                    i9 = 8388608;
                    i10 = i8 | i9;
                    num3 = num10;
                case 24:
                    i8 = i10;
                    trailer = (Trailer) mo15789a.mo16093q(serialDescriptor, 24, Trailer$$serializer.INSTANCE, trailer);
                    i9 = 16777216;
                    i10 = i8 | i9;
                    num3 = num10;
                case 25:
                    i8 = i10;
                    mediaRelationConnection = (MediaRelationConnection) mo15789a.mo16095u(serialDescriptor, 25, MediaRelationConnection$$serializer.INSTANCE, mediaRelationConnection);
                    i9 = 33554432;
                    i10 = i8 | i9;
                    num3 = num10;
                case 26:
                    i8 = i10;
                    list = (List) mo15789a.mo16095u(serialDescriptor, 26, (KSerializer) interfaceC0908gArr[26].getValue(), list);
                    i9 = 67108864;
                    i10 = i8 | i9;
                    num3 = num10;
                default:
                    throw new C10809e(mo18536n);
            }
        }
        Integer num12 = num3;
        FuzzyDate fuzzyDate4 = fuzzyDate2;
        NextAiringEpisode nextAiringEpisode4 = nextAiringEpisode;
        String str9 = str5;
        String str10 = str6;
        int i12 = i10;
        Integer num13 = num4;
        Integer num14 = num5;
        MediaTitle mediaTitle2 = mediaTitle;
        mo15789a.mo16087b(serialDescriptor);
        return new Media(i12, i11, num14, mediaTitle2, str3, coverImage, str4, str9, str10, num6, num7, num8, str7, num9, num12, num2, num13, z10, str2, list2, list3, studioConnection, nextAiringEpisode4, fuzzyDate3, fuzzyDate4, trailer, mediaRelationConnection, list, (AbstractC11581Z) null);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Media media) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(media, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        Media.write$Self$app_mobileRelease(media, mo15800a, serialDescriptor);
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
