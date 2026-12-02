package p401u1;

import android.R;
import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;
import fr.acinq.secp256k1.Secp256k1CFunctions;

/* renamed from: u1.d */
/* loaded from: classes.dex */
public final class C11209d {

    /* renamed from: c */
    public static final C11209d f47655c;

    /* renamed from: d */
    public static final C11209d f47656d;

    /* renamed from: e */
    public static final C11209d f47657e;

    /* renamed from: f */
    public static final C11209d f47658f;

    /* renamed from: g */
    public static final C11209d f47659g;

    /* renamed from: h */
    public static final C11209d f47660h;

    /* renamed from: i */
    public static final C11209d f47661i;

    /* renamed from: j */
    public static final C11209d f47662j;

    /* renamed from: a */
    public final Object f47663a;

    /* renamed from: b */
    public final int f47664b;

    static {
        new C11209d(null, 1, null, null);
        new C11209d(null, 2, null, null);
        new C11209d(null, 4, null, null);
        new C11209d(null, 8, null, null);
        new C11209d(null, 16, null, null);
        new C11209d(null, 32, null, null);
        f47655c = new C11209d(null, 64, null, null);
        f47656d = new C11209d(null, 128, null, null);
        new C11209d(null, 256, null, AbstractC11215j.class);
        new C11209d(null, Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN, null, AbstractC11215j.class);
        new C11209d(null, 1024, null, AbstractC11216k.class);
        new C11209d(null, 2048, null, AbstractC11216k.class);
        f47657e = new C11209d(null, 4096, null, null);
        f47658f = new C11209d(null, 8192, null, null);
        new C11209d(null, 16384, null, null);
        new C11209d(null, 32768, null, null);
        new C11209d(null, 65536, null, null);
        new C11209d(null, 131072, null, AbstractC11220o.class);
        new C11209d(null, 262144, null, null);
        new C11209d(null, 524288, null, null);
        new C11209d(null, 1048576, null, null);
        new C11209d(null, 2097152, null, AbstractC11221p.class);
        int i8 = Build.VERSION.SDK_INT;
        new C11209d(i8 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN : null, R.id.accessibilityActionShowOnScreen, null, null);
        new C11209d(i8 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION : null, R.id.accessibilityActionScrollToPosition, null, AbstractC11218m.class);
        f47659g = new C11209d(i8 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP : null, R.id.accessibilityActionScrollUp, null, null);
        f47660h = new C11209d(i8 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT : null, R.id.accessibilityActionScrollLeft, null, null);
        f47661i = new C11209d(i8 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN : null, R.id.accessibilityActionScrollDown, null, null);
        f47662j = new C11209d(i8 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT : null, R.id.accessibilityActionScrollRight, null, null);
        new C11209d(i8 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, R.id.accessibilityActionPageUp, null, null);
        new C11209d(i8 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN : null, R.id.accessibilityActionPageDown, null, null);
        new C11209d(i8 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, R.id.accessibilityActionPageLeft, null, null);
        new C11209d(i8 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT : null, R.id.accessibilityActionPageRight, null, null);
        new C11209d(i8 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK : null, R.id.accessibilityActionContextClick, null, null);
        new C11209d(i8 >= 24 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS : null, R.id.accessibilityActionSetProgress, null, AbstractC11219n.class);
        new C11209d(i8 >= 26 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW : null, R.id.accessibilityActionMoveWindow, null, AbstractC11217l.class);
        new C11209d(i8 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null, R.id.accessibilityActionShowTooltip, null, null);
        new C11209d(i8 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP : null, R.id.accessibilityActionHideTooltip, null, null);
        new C11209d(i8 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, R.id.accessibilityActionPressAndHold, null, null);
        new C11209d(i8 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER : null, R.id.accessibilityActionImeEnter, null, null);
        new C11209d(i8 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, R.id.accessibilityActionDragStart, null, null);
        new C11209d(i8 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP : null, R.id.accessibilityActionDragDrop, null, null);
        new C11209d(i8 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL : null, R.id.accessibilityActionDragCancel, null, null);
        new C11209d(i8 >= 33 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS : null, R.id.accessibilityActionShowTextSuggestions, null, null);
        new C11209d(i8 >= 34 ? AbstractC11211f.m18424a() : null, R.id.accessibilityActionScrollInDirection, null, null);
    }

    public C11209d(int i8, String str) {
        this(null, i8, str, null);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C11209d)) {
            return false;
        }
        Object obj2 = ((C11209d) obj).f47663a;
        Object obj3 = this.f47663a;
        return obj3 == null ? obj2 == null : obj3.equals(obj2);
    }

    public final int hashCode() {
        Object obj = this.f47663a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AccessibilityActionCompat: ");
        String m18428d = C11212g.m18428d(this.f47664b);
        if (m18428d.equals("ACTION_UNKNOWN")) {
            Object obj = this.f47663a;
            if (((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel() != null) {
                m18428d = ((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel().toString();
            }
        }
        sb.append(m18428d);
        return sb.toString();
    }

    public C11209d(Object obj, int i8, String str, Class cls) {
        this.f47664b = i8;
        if (obj == null) {
            this.f47663a = new AccessibilityNodeInfo.AccessibilityAction(i8, str);
        } else {
            this.f47663a = obj;
        }
    }
}
