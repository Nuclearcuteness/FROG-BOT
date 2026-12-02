package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import com.google.android.gms.internal.cast.AbstractC6689e;
import p294i.AbstractC7721a;
import p349o.AbstractC10307c;
import p349o.C10306b;
import p349o.C10319o;
import p349o.InterfaceC10316l;
import p349o.InterfaceC10330z;
import p349o.MenuC10317m;
import p358p.C10434b0;
import p358p.InterfaceC10460k;

/* loaded from: classes3.dex */
public class ActionMenuItemView extends C10434b0 implements InterfaceC10330z, View.OnClickListener, InterfaceC10460k {

    /* renamed from: A */
    public boolean f24126A;

    /* renamed from: B */
    public final int f24127B;

    /* renamed from: C */
    public int f24128C;

    /* renamed from: D */
    public final int f24129D;

    /* renamed from: t */
    public C10319o f24130t;

    /* renamed from: u */
    public CharSequence f24131u;

    /* renamed from: v */
    public Drawable f24132v;

    /* renamed from: w */
    public InterfaceC10316l f24133w;

    /* renamed from: x */
    public C10306b f24134x;

    /* renamed from: y */
    public AbstractC10307c f24135y;

    /* renamed from: z */
    public boolean f24136z;

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Resources resources = context.getResources();
        this.f24136z = m10115h();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC7721a.f31569c, 0, 0);
        this.f24127B = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        obtainStyledAttributes.recycle();
        this.f24129D = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f24128C = -1;
        setSaveEnabled(false);
    }

    @Override // p349o.InterfaceC10330z
    /* renamed from: a */
    public final void mo10112a(C10319o c10319o) {
        this.f24130t = c10319o;
        setIcon(c10319o.getIcon());
        setTitle(c10319o.getTitleCondensed());
        setId(c10319o.f44078a);
        setVisibility(c10319o.isVisible() ? 0 : 8);
        setEnabled(c10319o.isEnabled());
        if (c10319o.hasSubMenu() && this.f24134x == null) {
            this.f24134x = new C10306b(this);
        }
    }

    @Override // p358p.InterfaceC10460k
    /* renamed from: b */
    public final boolean mo10113b() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // p358p.InterfaceC10460k
    /* renamed from: c */
    public final boolean mo10114c() {
        return !TextUtils.isEmpty(getText()) && this.f24130t.getIcon() == null;
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // p349o.InterfaceC10330z
    public C10319o getItemData() {
        return this.f24130t;
    }

    /* renamed from: h */
    public final boolean m10115h() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i8 = configuration.screenWidthDp;
        int i9 = configuration.screenHeightDp;
        if (i8 < 480) {
            return (i8 >= 640 && i9 >= 480) || configuration.orientation == 2;
        }
        return true;
    }

    /* renamed from: i */
    public final void m10116i() {
        boolean z8 = true;
        boolean z9 = !TextUtils.isEmpty(this.f24131u);
        if (this.f24132v != null && ((this.f24130t.f44102y & 4) != 4 || (!this.f24136z && !this.f24126A))) {
            z8 = false;
        }
        boolean z10 = z9 & z8;
        setText(z10 ? this.f24131u : null);
        CharSequence charSequence = this.f24130t.f44094q;
        if (TextUtils.isEmpty(charSequence)) {
            setContentDescription(z10 ? null : this.f24130t.f44082e);
        } else {
            setContentDescription(charSequence);
        }
        CharSequence charSequence2 = this.f24130t.f44095r;
        if (TextUtils.isEmpty(charSequence2)) {
            AbstractC6689e.m11953V(this, z10 ? null : this.f24130t.f44082e);
        } else {
            AbstractC6689e.m11953V(this, charSequence2);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InterfaceC10316l interfaceC10316l = this.f24133w;
        if (interfaceC10316l != null) {
            interfaceC10316l.mo10118b(this.f24130t);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f24136z = m10115h();
        m10116i();
    }

    @Override // p358p.C10434b0, android.widget.TextView, android.view.View
    public final void onMeasure(int i8, int i9) {
        int i10;
        boolean isEmpty = TextUtils.isEmpty(getText());
        if (!isEmpty && (i10 = this.f24128C) >= 0) {
            super.setPadding(i10, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i8, i9);
        int mode = View.MeasureSpec.getMode(i8);
        int size = View.MeasureSpec.getSize(i8);
        int measuredWidth = getMeasuredWidth();
        int i11 = this.f24127B;
        int min = mode == Integer.MIN_VALUE ? Math.min(size, i11) : i11;
        if (mode != 1073741824 && i11 > 0 && measuredWidth < min) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), i9);
        }
        if (!isEmpty || this.f24132v == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.f24132v.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C10306b c10306b;
        if (this.f24130t.hasSubMenu() && (c10306b = this.f24134x) != null && c10306b.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCheckable(boolean z8) {
    }

    public void setChecked(boolean z8) {
    }

    public void setExpandedFormat(boolean z8) {
        if (this.f24126A != z8) {
            this.f24126A = z8;
            C10319o c10319o = this.f24130t;
            if (c10319o != null) {
                MenuC10317m menuC10317m = c10319o.f44091n;
                menuC10317m.f44058k = true;
                menuC10317m.m16504p(true);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f24132v = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i8 = this.f24129D;
            if (intrinsicWidth > i8) {
                intrinsicHeight = (int) (intrinsicHeight * (i8 / intrinsicWidth));
                intrinsicWidth = i8;
            }
            if (intrinsicHeight > i8) {
                intrinsicWidth = (int) (intrinsicWidth * (i8 / intrinsicHeight));
            } else {
                i8 = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i8);
        }
        setCompoundDrawables(drawable, null, null, null);
        m10116i();
    }

    public void setItemInvoker(InterfaceC10316l interfaceC10316l) {
        this.f24133w = interfaceC10316l;
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i8, int i9, int i10, int i11) {
        this.f24128C = i8;
        super.setPadding(i8, i9, i10, i11);
    }

    public void setPopupCallback(AbstractC10307c abstractC10307c) {
        this.f24135y = abstractC10307c;
    }

    public void setTitle(CharSequence charSequence) {
        this.f24131u = charSequence;
        m10116i();
    }
}
