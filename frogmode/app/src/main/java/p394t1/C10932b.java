package p394t1;

import android.os.Bundle;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import com.frogmode.skeleton.R;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;
import p009B0.C0307x;
import p401u1.C11209d;
import p401u1.C11212g;

/* renamed from: t1.b */
/* loaded from: classes.dex */
public class C10932b {

    /* renamed from: c */
    public static final View.AccessibilityDelegate f46545c = new View.AccessibilityDelegate();

    /* renamed from: a */
    public final View.AccessibilityDelegate f46546a;

    /* renamed from: b */
    public final C10930a f46547b;

    public C10932b() {
        this(f46545c);
    }

    /* renamed from: a */
    public boolean mo1723a(View view, AccessibilityEvent accessibilityEvent) {
        return this.f46546a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    /* renamed from: b */
    public C0307x mo1724b(View view) {
        AccessibilityNodeProvider accessibilityNodeProvider = this.f46546a.getAccessibilityNodeProvider(view);
        if (accessibilityNodeProvider != null) {
            return new C0307x(25, accessibilityNodeProvider);
        }
        return null;
    }

    /* renamed from: c */
    public void mo1725c(View view, AccessibilityEvent accessibilityEvent) {
        this.f46546a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    /* renamed from: d */
    public void mo1726d(View view, C11212g c11212g) {
        this.f46546a.onInitializeAccessibilityNodeInfo(view, c11212g.f47666a);
    }

    /* renamed from: e */
    public void mo1727e(View view, AccessibilityEvent accessibilityEvent) {
        this.f46546a.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    /* renamed from: f */
    public boolean mo1728f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.f46546a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    /* renamed from: g */
    public boolean mo1729g(View view, int i8, Bundle bundle) {
        WeakReference weakReference;
        ClickableSpan clickableSpan;
        List list = (List) view.getTag(R.id.tag_accessibility_actions);
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        for (int i9 = 0; i9 < list.size() && ((AccessibilityNodeInfo.AccessibilityAction) ((C11209d) list.get(i9)).f47663a).getId() != i8; i9++) {
        }
        boolean performAccessibilityAction = this.f46546a.performAccessibilityAction(view, i8, bundle);
        if (performAccessibilityAction || i8 != R.id.accessibility_action_clickable_span || bundle == null) {
            return performAccessibilityAction;
        }
        int i10 = bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1);
        SparseArray sparseArray = (SparseArray) view.getTag(R.id.tag_accessibility_clickable_spans);
        if (sparseArray != null && (weakReference = (WeakReference) sparseArray.get(i10)) != null && (clickableSpan = (ClickableSpan) weakReference.get()) != null) {
            CharSequence text = view.createAccessibilityNodeInfo().getText();
            ClickableSpan[] clickableSpanArr = text instanceof Spanned ? (ClickableSpan[]) ((Spanned) text).getSpans(0, text.length(), ClickableSpan.class) : null;
            for (int i11 = 0; clickableSpanArr != null && i11 < clickableSpanArr.length; i11++) {
                if (clickableSpan.equals(clickableSpanArr[i11])) {
                    clickableSpan.onClick(view);
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: h */
    public void mo1730h(View view, int i8) {
        this.f46546a.sendAccessibilityEvent(view, i8);
    }

    /* renamed from: i */
    public void mo1731i(View view, AccessibilityEvent accessibilityEvent) {
        this.f46546a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }

    public C10932b(View.AccessibilityDelegate accessibilityDelegate) {
        this.f46546a = accessibilityDelegate;
        this.f46547b = new C10930a(this);
    }
}
