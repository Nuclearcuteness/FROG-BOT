package p360p1;

import android.os.LocaleList;
import java.util.Locale;
import p300i5.AbstractC8091f0;

/* renamed from: p1.h */
/* loaded from: classes3.dex */
public final class C10558h implements InterfaceC10557g {

    /* renamed from: a */
    public final LocaleList f44734a;

    public C10558h(Object obj) {
        this.f44734a = AbstractC8091f0.m13740e(obj);
    }

    @Override // p360p1.InterfaceC10557g
    /* renamed from: a */
    public final String mo17074a() {
        String languageTags;
        languageTags = this.f44734a.toLanguageTags();
        return languageTags;
    }

    @Override // p360p1.InterfaceC10557g
    /* renamed from: b */
    public final Object mo17075b() {
        return this.f44734a;
    }

    public final boolean equals(Object obj) {
        boolean equals;
        equals = this.f44734a.equals(((InterfaceC10557g) obj).mo17075b());
        return equals;
    }

    @Override // p360p1.InterfaceC10557g
    public final Locale get(int i8) {
        Locale locale;
        locale = this.f44734a.get(i8);
        return locale;
    }

    public final int hashCode() {
        int hashCode;
        hashCode = this.f44734a.hashCode();
        return hashCode;
    }

    public final String toString() {
        String localeList;
        localeList = this.f44734a.toString();
        return localeList;
    }
}
