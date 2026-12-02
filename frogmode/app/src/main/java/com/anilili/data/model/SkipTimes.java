package com.anilili.data.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11572P;
import p414v7.AbstractC11581Z;
import p414v7.C11589d0;
import p414v7.C11616r;

/* loaded from: classes3.dex */
public final class SkipTimes {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);
    private final Double introEnd;
    private final String introSkipId;
    private final Double introStart;
    private final Double outroEnd;
    private final String outroSkipId;
    private final Double outroStart;
    private final Double recapEnd;
    private final String recapSkipId;
    private final Double recapStart;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return SkipTimes$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    public /* synthetic */ SkipTimes(int i8, Double d8, Double d9, Double d10, Double d11, Double d12, Double d13, String str, String str2, String str3, AbstractC11581Z abstractC11581Z) {
        if (15 != (i8 & 15)) {
            AbstractC11572P.m18854e(i8, 15, SkipTimes$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.introStart = d8;
        this.introEnd = d9;
        this.outroStart = d10;
        this.outroEnd = d11;
        if ((i8 & 16) == 0) {
            this.recapStart = null;
        } else {
            this.recapStart = d12;
        }
        if ((i8 & 32) == 0) {
            this.recapEnd = null;
        } else {
            this.recapEnd = d13;
        }
        if ((i8 & 64) == 0) {
            this.introSkipId = null;
        } else {
            this.introSkipId = str;
        }
        if ((i8 & 128) == 0) {
            this.outroSkipId = null;
        } else {
            this.outroSkipId = str2;
        }
        if ((i8 & 256) == 0) {
            this.recapSkipId = null;
        } else {
            this.recapSkipId = str3;
        }
    }

    public static /* synthetic */ SkipTimes copy$default(SkipTimes skipTimes, Double d8, Double d9, Double d10, Double d11, Double d12, Double d13, String str, String str2, String str3, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            d8 = skipTimes.introStart;
        }
        if ((i8 & 2) != 0) {
            d9 = skipTimes.introEnd;
        }
        if ((i8 & 4) != 0) {
            d10 = skipTimes.outroStart;
        }
        if ((i8 & 8) != 0) {
            d11 = skipTimes.outroEnd;
        }
        if ((i8 & 16) != 0) {
            d12 = skipTimes.recapStart;
        }
        if ((i8 & 32) != 0) {
            d13 = skipTimes.recapEnd;
        }
        if ((i8 & 64) != 0) {
            str = skipTimes.introSkipId;
        }
        if ((i8 & 128) != 0) {
            str2 = skipTimes.outroSkipId;
        }
        if ((i8 & 256) != 0) {
            str3 = skipTimes.recapSkipId;
        }
        String str4 = str2;
        String str5 = str3;
        Double d14 = d13;
        String str6 = str;
        Double d15 = d12;
        Double d16 = d10;
        return skipTimes.copy(d8, d9, d16, d11, d15, d14, str6, str4, str5);
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(SkipTimes skipTimes, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        C11616r c11616r = C11616r.f49266a;
        interfaceC11322b.mo16150F(serialDescriptor, 0, c11616r, skipTimes.introStart);
        interfaceC11322b.mo16150F(serialDescriptor, 1, c11616r, skipTimes.introEnd);
        interfaceC11322b.mo16150F(serialDescriptor, 2, c11616r, skipTimes.outroStart);
        interfaceC11322b.mo16150F(serialDescriptor, 3, c11616r, skipTimes.outroEnd);
        if (interfaceC11322b.mo16156n(serialDescriptor, 4) || skipTimes.recapStart != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 4, c11616r, skipTimes.recapStart);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 5) || skipTimes.recapEnd != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 5, c11616r, skipTimes.recapEnd);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 6) || skipTimes.introSkipId != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 6, C11589d0.f49223a, skipTimes.introSkipId);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 7) || skipTimes.outroSkipId != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 7, C11589d0.f49223a, skipTimes.outroSkipId);
        }
        if (!interfaceC11322b.mo16156n(serialDescriptor, 8) && skipTimes.recapSkipId == null) {
            return;
        }
        interfaceC11322b.mo16150F(serialDescriptor, 8, C11589d0.f49223a, skipTimes.recapSkipId);
    }

    public final Double component1() {
        return this.introStart;
    }

    public final Double component2() {
        return this.introEnd;
    }

    public final Double component3() {
        return this.outroStart;
    }

    public final Double component4() {
        return this.outroEnd;
    }

    public final Double component5() {
        return this.recapStart;
    }

    public final Double component6() {
        return this.recapEnd;
    }

    public final String component7() {
        return this.introSkipId;
    }

    public final String component8() {
        return this.outroSkipId;
    }

    public final String component9() {
        return this.recapSkipId;
    }

    public final SkipTimes copy(Double d8, Double d9, Double d10, Double d11, Double d12, Double d13, String str, String str2, String str3) {
        return new SkipTimes(d8, d9, d10, d11, d12, d13, str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SkipTimes)) {
            return false;
        }
        SkipTimes skipTimes = (SkipTimes) obj;
        return AbstractC5444k.m9023c(this.introStart, skipTimes.introStart) && AbstractC5444k.m9023c(this.introEnd, skipTimes.introEnd) && AbstractC5444k.m9023c(this.outroStart, skipTimes.outroStart) && AbstractC5444k.m9023c(this.outroEnd, skipTimes.outroEnd) && AbstractC5444k.m9023c(this.recapStart, skipTimes.recapStart) && AbstractC5444k.m9023c(this.recapEnd, skipTimes.recapEnd) && AbstractC5444k.m9023c(this.introSkipId, skipTimes.introSkipId) && AbstractC5444k.m9023c(this.outroSkipId, skipTimes.outroSkipId) && AbstractC5444k.m9023c(this.recapSkipId, skipTimes.recapSkipId);
    }

    public final Double getIntroEnd() {
        return this.introEnd;
    }

    public final String getIntroSkipId() {
        return this.introSkipId;
    }

    public final Double getIntroStart() {
        return this.introStart;
    }

    public final Double getOutroEnd() {
        return this.outroEnd;
    }

    public final String getOutroSkipId() {
        return this.outroSkipId;
    }

    public final Double getOutroStart() {
        return this.outroStart;
    }

    public final Double getRecapEnd() {
        return this.recapEnd;
    }

    public final String getRecapSkipId() {
        return this.recapSkipId;
    }

    public final Double getRecapStart() {
        return this.recapStart;
    }

    public int hashCode() {
        Double d8 = this.introStart;
        int hashCode = (d8 == null ? 0 : d8.hashCode()) * 31;
        Double d9 = this.introEnd;
        int hashCode2 = (hashCode + (d9 == null ? 0 : d9.hashCode())) * 31;
        Double d10 = this.outroStart;
        int hashCode3 = (hashCode2 + (d10 == null ? 0 : d10.hashCode())) * 31;
        Double d11 = this.outroEnd;
        int hashCode4 = (hashCode3 + (d11 == null ? 0 : d11.hashCode())) * 31;
        Double d12 = this.recapStart;
        int hashCode5 = (hashCode4 + (d12 == null ? 0 : d12.hashCode())) * 31;
        Double d13 = this.recapEnd;
        int hashCode6 = (hashCode5 + (d13 == null ? 0 : d13.hashCode())) * 31;
        String str = this.introSkipId;
        int hashCode7 = (hashCode6 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.outroSkipId;
        int hashCode8 = (hashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.recapSkipId;
        return hashCode8 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        Double d8 = this.introStart;
        Double d9 = this.introEnd;
        Double d10 = this.outroStart;
        Double d11 = this.outroEnd;
        Double d12 = this.recapStart;
        Double d13 = this.recapEnd;
        String str = this.introSkipId;
        String str2 = this.outroSkipId;
        String str3 = this.recapSkipId;
        StringBuilder sb = new StringBuilder("SkipTimes(introStart=");
        sb.append(d8);
        sb.append(", introEnd=");
        sb.append(d9);
        sb.append(", outroStart=");
        sb.append(d10);
        sb.append(", outroEnd=");
        sb.append(d11);
        sb.append(", recapStart=");
        sb.append(d12);
        sb.append(", recapEnd=");
        sb.append(d13);
        sb.append(", introSkipId=");
        AbstractC0203L.m525z(sb, str, ", outroSkipId=", str2, ", recapSkipId=");
        return AbstractC5147m.m8448s(sb, str3, ")");
    }

    public SkipTimes(Double d8, Double d9, Double d10, Double d11, Double d12, Double d13, String str, String str2, String str3) {
        this.introStart = d8;
        this.introEnd = d9;
        this.outroStart = d10;
        this.outroEnd = d11;
        this.recapStart = d12;
        this.recapEnd = d13;
        this.introSkipId = str;
        this.outroSkipId = str2;
        this.recapSkipId = str3;
    }

    public /* synthetic */ SkipTimes(Double d8, Double d9, Double d10, Double d11, Double d12, Double d13, String str, String str2, String str3, int i8, AbstractC5439f abstractC5439f) {
        this(d8, d9, d10, d11, (i8 & 16) != 0 ? null : d12, (i8 & 32) != 0 ? null : d13, (i8 & 64) != 0 ? null : str, (i8 & 128) != 0 ? null : str2, (i8 & 256) != 0 ? null : str3);
    }
}
