package p358p;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import com.frogmode.skeleton.R;
import p349o.ViewTreeObserverOnGlobalLayoutListenerC10308d;

/* renamed from: p.N */
/* loaded from: classes3.dex */
public final class C10405N extends AbstractC10388E0 implements InterfaceC10409P {

    /* renamed from: O */
    public CharSequence f44355O;

    /* renamed from: P */
    public C10399K f44356P;

    /* renamed from: Q */
    public final Rect f44357Q;

    /* renamed from: R */
    public int f44358R;

    /* renamed from: S */
    public final /* synthetic */ C10411Q f44359S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10405N(C10411Q c10411q, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.spinnerStyle);
        this.f44359S = c10411q;
        this.f44357Q = new Rect();
        this.f44295A = c10411q;
        this.f44304J = true;
        this.f44305K.setFocusable(true);
        this.f44296B = new C10401L(this);
    }

    @Override // p358p.InterfaceC10409P
    /* renamed from: g */
    public final void mo16667g(CharSequence charSequence) {
        this.f44355O = charSequence;
    }

    @Override // p358p.InterfaceC10409P
    /* renamed from: j */
    public final void mo16670j(int i8) {
        this.f44358R = i8;
    }

    @Override // p358p.InterfaceC10409P
    /* renamed from: l */
    public final void mo16672l(int i8, int i9) {
        ViewTreeObserver viewTreeObserver;
        C10379A c10379a = this.f44305K;
        boolean isShowing = c10379a.isShowing();
        m16689s();
        this.f44305K.setInputMethodMode(2);
        mo16422c();
        C10476r0 c10476r0 = this.f44308o;
        c10476r0.setChoiceMode(1);
        c10476r0.setTextDirection(i8);
        c10476r0.setTextAlignment(i9);
        C10411Q c10411q = this.f44359S;
        int selectedItemPosition = c10411q.getSelectedItemPosition();
        C10476r0 c10476r02 = this.f44308o;
        if (c10379a.isShowing() && c10476r02 != null) {
            c10476r02.setListSelectionHidden(false);
            c10476r02.setSelection(selectedItemPosition);
            if (c10476r02.getChoiceMode() != 0) {
                c10476r02.setItemChecked(selectedItemPosition, true);
            }
        }
        if (isShowing || (viewTreeObserver = c10411q.getViewTreeObserver()) == null) {
            return;
        }
        ViewTreeObserverOnGlobalLayoutListenerC10308d viewTreeObserverOnGlobalLayoutListenerC10308d = new ViewTreeObserverOnGlobalLayoutListenerC10308d(3, this);
        viewTreeObserver.addOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC10308d);
        this.f44305K.setOnDismissListener(new C10403M(this, viewTreeObserverOnGlobalLayoutListenerC10308d));
    }

    @Override // p358p.InterfaceC10409P
    /* renamed from: o */
    public final CharSequence mo16674o() {
        return this.f44355O;
    }

    @Override // p358p.AbstractC10388E0, p358p.InterfaceC10409P
    /* renamed from: p */
    public final void mo16655p(ListAdapter listAdapter) {
        super.mo16655p(listAdapter);
        this.f44356P = (C10399K) listAdapter;
    }

    /* renamed from: s */
    public final void m16689s() {
        int i8;
        C10379A c10379a = this.f44305K;
        Drawable background = c10379a.getBackground();
        C10411Q c10411q = this.f44359S;
        if (background != null) {
            background.getPadding(c10411q.f44377t);
            boolean z8 = AbstractC10462k1.f44505a;
            int layoutDirection = c10411q.getLayoutDirection();
            Rect rect = c10411q.f44377t;
            i8 = layoutDirection == 1 ? rect.right : -rect.left;
        } else {
            Rect rect2 = c10411q.f44377t;
            rect2.right = 0;
            rect2.left = 0;
            i8 = 0;
        }
        int paddingLeft = c10411q.getPaddingLeft();
        int paddingRight = c10411q.getPaddingRight();
        int width = c10411q.getWidth();
        int i9 = c10411q.f44376s;
        if (i9 == -2) {
            int m16691a = c10411q.m16691a(this.f44356P, c10379a.getBackground());
            int i10 = c10411q.getContext().getResources().getDisplayMetrics().widthPixels;
            Rect rect3 = c10411q.f44377t;
            int i11 = (i10 - rect3.left) - rect3.right;
            if (m16691a > i11) {
                m16691a = i11;
            }
            m16657r(Math.max(m16691a, (width - paddingLeft) - paddingRight));
        } else if (i9 == -1) {
            m16657r((width - paddingLeft) - paddingRight);
        } else {
            m16657r(i9);
        }
        boolean z9 = AbstractC10462k1.f44505a;
        this.f44311r = c10411q.getLayoutDirection() == 1 ? (((width - paddingRight) - this.f44310q) - this.f44358R) + i8 : paddingLeft + this.f44358R + i8;
    }
}
