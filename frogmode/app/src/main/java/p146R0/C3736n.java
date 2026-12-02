package p146R0;

import android.os.Build;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import p163T0.C4464f;

/* renamed from: R0.n */
/* loaded from: classes.dex */
public final class C3736n {

    /* renamed from: a */
    public final CharSequence f13534a;

    /* renamed from: b */
    public final TextPaint f13535b;

    /* renamed from: c */
    public final int f13536c;

    /* renamed from: d */
    public float f13537d = Float.NaN;

    /* renamed from: e */
    public float f13538e = Float.NaN;

    /* renamed from: f */
    public BoringLayout.Metrics f13539f;

    /* renamed from: g */
    public boolean f13540g;

    public C3736n(CharSequence charSequence, TextPaint textPaint, int i8) {
        this.f13534a = charSequence;
        this.f13535b = textPaint;
        this.f13536c = i8;
    }

    /* renamed from: a */
    public final BoringLayout.Metrics m6929a() {
        if (!this.f13540g) {
            TextDirectionHeuristic m6891a = AbstractC3722B.m6891a(this.f13536c);
            int i8 = Build.VERSION.SDK_INT;
            CharSequence charSequence = this.f13534a;
            TextPaint textPaint = this.f13535b;
            this.f13539f = i8 >= 33 ? AbstractC3726d.m6902b(charSequence, textPaint, m6891a) : AbstractC3727e.m6905b(charSequence, textPaint, m6891a);
            this.f13540g = true;
        }
        return this.f13539f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0059, code lost:
    
        if (r3.nextSpanTransition(-1, r3.length(), p163T0.C4463e.class) != r3.length()) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0062, code lost:
    
        if (r2.getLetterSpacing() == 0.0f) goto L28;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float m6930b() {
        if (!Float.isNaN(this.f13537d)) {
            return this.f13537d;
        }
        BoringLayout.Metrics m6929a = m6929a();
        float f8 = m6929a != null ? m6929a.width : -1;
        TextPaint textPaint = this.f13535b;
        CharSequence charSequence = this.f13534a;
        if (f8 < 0.0f) {
            f8 = (float) Math.ceil(Layout.getDesiredWidth(charSequence, 0, charSequence.length(), textPaint));
        }
        if (f8 != 0.0f) {
            if (charSequence instanceof Spanned) {
                Spanned spanned = (Spanned) charSequence;
                if (spanned.nextSpanTransition(-1, spanned.length(), C4464f.class) == spanned.length()) {
                }
                f8 += 0.5f;
            }
        }
        this.f13537d = f8;
        return f8;
    }
}
