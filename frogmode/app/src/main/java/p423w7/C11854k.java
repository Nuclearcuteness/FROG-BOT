package p423w7;

import p195W6.AbstractC5444k;

/* renamed from: w7.k */
/* loaded from: classes.dex */
public final class C11854k {

    /* renamed from: a */
    public final boolean f50163a;

    /* renamed from: b */
    public final boolean f50164b;

    /* renamed from: c */
    public final boolean f50165c;

    /* renamed from: d */
    public final boolean f50166d;

    /* renamed from: e */
    public final boolean f50167e;

    /* renamed from: f */
    public final String f50168f;

    /* renamed from: g */
    public final boolean f50169g;

    /* renamed from: h */
    public final String f50170h;

    /* renamed from: i */
    public final boolean f50171i;

    /* renamed from: j */
    public final EnumC11844a f50172j;

    public C11854k(boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, String str, boolean z13, String str2, boolean z14, EnumC11844a enumC11844a) {
        AbstractC5444k.m9028h(str, "prettyPrintIndent");
        AbstractC5444k.m9028h(str2, "classDiscriminator");
        AbstractC5444k.m9028h(enumC11844a, "classDiscriminatorMode");
        this.f50163a = z8;
        this.f50164b = z9;
        this.f50165c = z10;
        this.f50166d = z11;
        this.f50167e = z12;
        this.f50168f = str;
        this.f50169g = z13;
        this.f50170h = str2;
        this.f50171i = z14;
        this.f50172j = enumC11844a;
    }

    public final String toString() {
        return "JsonConfiguration(encodeDefaults=" + this.f50163a + ", ignoreUnknownKeys=" + this.f50164b + ", isLenient=" + this.f50165c + ", allowStructuredMapKeys=false, prettyPrint=" + this.f50166d + ", explicitNulls=" + this.f50167e + ", prettyPrintIndent='" + this.f50168f + "', coerceInputValues=" + this.f50169g + ", useArrayPolymorphism=false, classDiscriminator='" + this.f50170h + "', allowSpecialFloatingPointValues=false, useAlternativeNames=" + this.f50171i + ", namingStrategy=null, decodeEnumsCaseInsensitive=false, allowTrailingComma=false, allowComments=false, classDiscriminatorMode=" + this.f50172j + ')';
    }
}
