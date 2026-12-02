package com.anilili.data.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;
import p414v7.C11561E;

/* loaded from: classes.dex */
public final class FuzzyDate {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);
    private final Integer day;
    private final Integer month;
    private final Integer year;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return FuzzyDate$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    public FuzzyDate() {
        this((Integer) null, (Integer) null, (Integer) null, 7, (AbstractC5439f) null);
    }

    public static /* synthetic */ FuzzyDate copy$default(FuzzyDate fuzzyDate, Integer num, Integer num2, Integer num3, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            num = fuzzyDate.year;
        }
        if ((i8 & 2) != 0) {
            num2 = fuzzyDate.month;
        }
        if ((i8 & 4) != 0) {
            num3 = fuzzyDate.day;
        }
        return fuzzyDate.copy(num, num2, num3);
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(FuzzyDate fuzzyDate, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        if (interfaceC11322b.mo16156n(serialDescriptor, 0) || fuzzyDate.year != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 0, C11561E.f49173a, fuzzyDate.year);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 1) || fuzzyDate.month != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 1, C11561E.f49173a, fuzzyDate.month);
        }
        if (!interfaceC11322b.mo16156n(serialDescriptor, 2) && fuzzyDate.day == null) {
            return;
        }
        interfaceC11322b.mo16150F(serialDescriptor, 2, C11561E.f49173a, fuzzyDate.day);
    }

    public final Integer component1() {
        return this.year;
    }

    public final Integer component2() {
        return this.month;
    }

    public final Integer component3() {
        return this.day;
    }

    public final FuzzyDate copy(Integer num, Integer num2, Integer num3) {
        return new FuzzyDate(num, num2, num3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FuzzyDate)) {
            return false;
        }
        FuzzyDate fuzzyDate = (FuzzyDate) obj;
        return AbstractC5444k.m9023c(this.year, fuzzyDate.year) && AbstractC5444k.m9023c(this.month, fuzzyDate.month) && AbstractC5444k.m9023c(this.day, fuzzyDate.day);
    }

    public final Integer getDay() {
        return this.day;
    }

    public final Integer getMonth() {
        return this.month;
    }

    public final Integer getYear() {
        return this.year;
    }

    public int hashCode() {
        Integer num = this.year;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.month;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.day;
        return hashCode2 + (num3 != null ? num3.hashCode() : 0);
    }

    public String toString() {
        return "FuzzyDate(year=" + this.year + ", month=" + this.month + ", day=" + this.day + ")";
    }

    public /* synthetic */ FuzzyDate(int i8, Integer num, Integer num2, Integer num3, AbstractC11581Z abstractC11581Z) {
        if ((i8 & 1) == 0) {
            this.year = null;
        } else {
            this.year = num;
        }
        if ((i8 & 2) == 0) {
            this.month = null;
        } else {
            this.month = num2;
        }
        if ((i8 & 4) == 0) {
            this.day = null;
        } else {
            this.day = num3;
        }
    }

    public FuzzyDate(Integer num, Integer num2, Integer num3) {
        this.year = num;
        this.month = num2;
        this.day = num3;
    }

    public /* synthetic */ FuzzyDate(Integer num, Integer num2, Integer num3, int i8, AbstractC5439f abstractC5439f) {
        this((i8 & 1) != 0 ? null : num, (i8 & 2) != 0 ? null : num2, (i8 & 4) != 0 ? null : num3);
    }
}
