package androidx.media3.p232ui;

import android.content.Context;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.CaptioningManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p190W1.C5213a;
import p190W1.C5214b;
import p190W1.InterfaceC5218f;
import p247c4.AbstractC6513v;
import p419w3.C11741P;
import p419w3.C11744c;
import p419w3.C11745d;
import p419w3.InterfaceC11735J;

/* loaded from: classes3.dex */
public final class SubtitleView extends FrameLayout {

    /* renamed from: m */
    public List f24947m;

    /* renamed from: n */
    public C11745d f24948n;

    /* renamed from: o */
    public int f24949o;

    /* renamed from: p */
    public float f24950p;

    /* renamed from: q */
    public float f24951q;

    /* renamed from: r */
    public boolean f24952r;

    /* renamed from: s */
    public boolean f24953s;

    /* renamed from: t */
    public int f24954t;

    /* renamed from: u */
    public InterfaceC11735J f24955u;

    /* renamed from: v */
    public View f24956v;

    public SubtitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24947m = Collections.EMPTY_LIST;
        this.f24948n = C11745d.f49696g;
        this.f24949o = 0;
        this.f24950p = 0.0533f;
        this.f24951q = 0.08f;
        this.f24952r = true;
        this.f24953s = true;
        C11744c c11744c = new C11744c(context);
        this.f24955u = c11744c;
        this.f24956v = c11744c;
        addView(c11744c);
        this.f24954t = 1;
    }

    private List<C5214b> getCuesWithStylingPreferencesApplied() {
        if (this.f24952r && this.f24953s) {
            return this.f24947m;
        }
        ArrayList arrayList = new ArrayList(this.f24947m.size());
        for (int i8 = 0; i8 < this.f24947m.size(); i8++) {
            C5213a m8697a = ((C5214b) this.f24947m.get(i8)).m8697a();
            if (!this.f24952r) {
                m8697a.f20976n = false;
                CharSequence charSequence = m8697a.f20963a;
                if (charSequence instanceof Spanned) {
                    if (!(charSequence instanceof Spannable)) {
                        m8697a.f20963a = SpannableString.valueOf(charSequence);
                        m8697a.f20964b = null;
                    }
                    CharSequence charSequence2 = m8697a.f20963a;
                    charSequence2.getClass();
                    Spannable spannable = (Spannable) charSequence2;
                    for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
                        if (!(obj instanceof InterfaceC5218f)) {
                            spannable.removeSpan(obj);
                        }
                    }
                }
                AbstractC6513v.m11404I(m8697a);
            } else if (!this.f24953s) {
                AbstractC6513v.m11404I(m8697a);
            }
            arrayList.add(m8697a.m8695a());
        }
        return arrayList;
    }

    private float getUserCaptionFontScale() {
        CaptioningManager captioningManager;
        if (isInEditMode() || (captioningManager = (CaptioningManager) getContext().getSystemService("captioning")) == null || !captioningManager.isEnabled()) {
            return 1.0f;
        }
        return captioningManager.getFontScale();
    }

    private C11745d getUserCaptionStyle() {
        boolean isInEditMode = isInEditMode();
        C11745d c11745d = C11745d.f49696g;
        if (isInEditMode) {
            return c11745d;
        }
        CaptioningManager captioningManager = (CaptioningManager) getContext().getSystemService("captioning");
        if (captioningManager != null && captioningManager.isEnabled()) {
            CaptioningManager.CaptionStyle userStyle = captioningManager.getUserStyle();
            c11745d = new C11745d(userStyle.hasForegroundColor() ? userStyle.foregroundColor : -1, userStyle.hasBackgroundColor() ? userStyle.backgroundColor : -16777216, userStyle.hasWindowColor() ? userStyle.windowColor : 0, userStyle.hasEdgeType() ? userStyle.edgeType : 0, userStyle.hasEdgeColor() ? userStyle.edgeColor : -1, userStyle.getTypeface());
        }
        return c11745d;
    }

    private <T extends View & InterfaceC11735J> void setView(T t4) {
        removeView(this.f24956v);
        View view = this.f24956v;
        if (view instanceof C11741P) {
            ((C11741P) view).f49682n.destroy();
        }
        this.f24956v = t4;
        this.f24955u = t4;
        addView(t4);
    }

    /* renamed from: a */
    public final void m10608a() {
        setStyle(getUserCaptionStyle());
    }

    /* renamed from: b */
    public final void m10609b() {
        setFractionalTextSize(getUserCaptionFontScale() * 0.0533f);
    }

    /* renamed from: c */
    public final void m10610c() {
        this.f24955u.mo18957a(getCuesWithStylingPreferencesApplied(), this.f24948n, this.f24950p, this.f24949o, this.f24951q);
    }

    public void setApplyEmbeddedFontSizes(boolean z8) {
        this.f24953s = z8;
        m10610c();
    }

    public void setApplyEmbeddedStyles(boolean z8) {
        this.f24952r = z8;
        m10610c();
    }

    public void setBottomPaddingFraction(float f8) {
        this.f24951q = f8;
        m10610c();
    }

    public void setCues(List<C5214b> list) {
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        this.f24947m = list;
        m10610c();
    }

    public void setFractionalTextSize(float f8) {
        this.f24949o = 0;
        this.f24950p = f8;
        m10610c();
    }

    public void setStyle(C11745d c11745d) {
        this.f24948n = c11745d;
        m10610c();
    }

    public void setViewType(int i8) {
        if (this.f24954t == i8) {
            return;
        }
        if (i8 == 1) {
            setView(new C11744c(getContext()));
        } else {
            if (i8 != 2) {
                throw new IllegalArgumentException();
            }
            setView(new C11741P(getContext()));
        }
        this.f24954t = i8;
    }
}
