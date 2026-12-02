package p303j;

import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.appcompat.widget.ContentFrameLayout;
import p248c5.AbstractC6537b;
import p341n.C10231c;

/* renamed from: j.s */
/* loaded from: classes3.dex */
public final class C8875s extends ContentFrameLayout {

    /* renamed from: u */
    public final /* synthetic */ LayoutInflaterFactory2C8877u f37089u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8875s(LayoutInflaterFactory2C8877u layoutInflaterFactory2C8877u, C10231c c10231c) {
        super(c10231c, null);
        this.f37089u = layoutInflaterFactory2C8877u;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return this.f37089u.m14725i(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            int x4 = (int) motionEvent.getX();
            int y8 = (int) motionEvent.getY();
            if (x4 < -5 || y8 < -5 || x4 > getWidth() + 5 || y8 > getHeight() + 5) {
                LayoutInflaterFactory2C8877u layoutInflaterFactory2C8877u = this.f37089u;
                layoutInflaterFactory2C8877u.m14724h(layoutInflaterFactory2C8877u.m14731o(0), true);
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void setBackgroundResource(int i8) {
        setBackgroundDrawable(AbstractC6537b.m11485D(getContext(), i8));
    }
}
