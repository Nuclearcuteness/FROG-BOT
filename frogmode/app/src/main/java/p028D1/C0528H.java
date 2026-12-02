package p028D1;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import java.util.stream.IntStream;
import p101L5.C2967i;
import p300i5.AbstractC7972S3;
import p304j$.util.stream.IntStream;

/* renamed from: D1.H */
/* loaded from: classes.dex */
public final class C0528H implements Spannable {

    /* renamed from: m */
    public boolean f1882m = false;

    /* renamed from: n */
    public Spannable f1883n;

    public C0528H(Spannable spannable) {
        this.f1883n = spannable;
    }

    /* renamed from: a */
    public final void m1313a() {
        Spannable spannable = this.f1883n;
        if (!this.f1882m) {
            if ((Build.VERSION.SDK_INT < 28 ? new C2967i(6) : new C0527G()).mo1312F(spannable)) {
                this.f1883n = new SpannableString(spannable);
            }
        }
        this.f1882m = true;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i8) {
        return this.f1883n.charAt(i8);
    }

    @Override // java.lang.CharSequence
    public final IntStream chars() {
        return IntStream.Wrapper.convert(AbstractC7972S3.m13598m(this.f1883n));
    }

    @Override // java.lang.CharSequence
    public final java.util.stream.IntStream codePoints() {
        return IntStream.Wrapper.convert(AbstractC7972S3.m13599n(this.f1883n));
    }

    @Override // android.text.Spanned
    public final int getSpanEnd(Object obj) {
        return this.f1883n.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanFlags(Object obj) {
        return this.f1883n.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanStart(Object obj) {
        return this.f1883n.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public final Object[] getSpans(int i8, int i9, Class cls) {
        return this.f1883n.getSpans(i8, i9, cls);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f1883n.length();
    }

    @Override // android.text.Spanned
    public final int nextSpanTransition(int i8, int i9, Class cls) {
        return this.f1883n.nextSpanTransition(i8, i9, cls);
    }

    @Override // android.text.Spannable
    public final void removeSpan(Object obj) {
        m1313a();
        this.f1883n.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public final void setSpan(Object obj, int i8, int i9, int i10) {
        m1313a();
        this.f1883n.setSpan(obj, i8, i9, i10);
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i8, int i9) {
        return this.f1883n.subSequence(i8, i9);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f1883n.toString();
    }

    @Override // java.lang.CharSequence
    public final p304j$.util.stream.IntStream chars() {
        return AbstractC7972S3.m13598m(this.f1883n);
    }

    @Override // java.lang.CharSequence
    public final p304j$.util.stream.IntStream codePoints() {
        return AbstractC7972S3.m13599n(this.f1883n);
    }
}
