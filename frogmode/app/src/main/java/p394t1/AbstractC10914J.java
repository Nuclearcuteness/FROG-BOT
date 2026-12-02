package p394t1;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import com.frogmode.skeleton.R;
import java.lang.reflect.Field;
import java.util.WeakHashMap;
import p358p.C10483v;
import p417w1.C11719j;

/* renamed from: t1.J */
/* loaded from: classes.dex */
public abstract class AbstractC10914J {

    /* renamed from: a */
    public static WeakHashMap f46500a = null;

    /* renamed from: b */
    public static Field f46501b = null;

    /* renamed from: c */
    public static boolean f46502c = false;

    /* renamed from: d */
    public static final C10971w f46503d = new C10971w();

    /* renamed from: e */
    public static final ViewTreeObserverOnGlobalLayoutListenerC10973y f46504e = new ViewTreeObserverOnGlobalLayoutListenerC10973y();

    /* renamed from: a */
    public static C10920P m17767a(View view) {
        if (f46500a == null) {
            f46500a = new WeakHashMap();
        }
        C10920P c10920p = (C10920P) f46500a.get(view);
        if (c10920p != null) {
            return c10920p;
        }
        C10920P c10920p2 = new C10920P(view);
        f46500a.put(view, c10920p2);
        return c10920p2;
    }

    /* renamed from: b */
    public static View.AccessibilityDelegate m17768b(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return AbstractC10910F.m17757a(view);
        }
        if (f46502c) {
            return null;
        }
        if (f46501b == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                f46501b = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                f46502c = true;
                return null;
            }
        }
        try {
            Object obj = f46501b.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            f46502c = true;
            return null;
        }
    }

    /* renamed from: c */
    public static String[] m17769c(C10483v c10483v) {
        return Build.VERSION.SDK_INT >= 31 ? AbstractC10912H.m17761a(c10483v) : (String[]) c10483v.getTag(R.id.tag_on_receive_content_mime_types);
    }

    /* renamed from: d */
    public static C10955m0 m17770d(View view) {
        return Build.VERSION.SDK_INT >= 23 ? AbstractC10907C.m17747a(view) : AbstractC10906B.m17741e(view);
    }

    /* renamed from: e */
    public static void m17771e(View view, int i8) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z8 = ((CharSequence) new C10972x(1).m17892a(view)) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z8) {
                AccessibilityEvent obtain = AccessibilityEvent.obtain();
                obtain.setEventType(z8 ? 32 : 2048);
                obtain.setContentChangeTypes(i8);
                if (z8) {
                    obtain.getText().add((CharSequence) new C10972x(1).m17892a(view));
                    if (view.getImportantForAccessibility() == 0) {
                        view.setImportantForAccessibility(1);
                    }
                }
                view.sendAccessibilityEventUnchecked(obtain);
                return;
            }
            if (i8 != 32) {
                if (view.getParent() != null) {
                    try {
                        view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i8);
                        return;
                    } catch (AbstractMethodError e3) {
                        Log.e("ViewCompat", view.getParent().getClass().getSimpleName().concat(" does not fully implement ViewParent"), e3);
                        return;
                    }
                }
                return;
            }
            AccessibilityEvent obtain2 = AccessibilityEvent.obtain();
            view.onInitializeAccessibilityEvent(obtain2);
            obtain2.setEventType(32);
            obtain2.setContentChangeTypes(i8);
            obtain2.setSource(view);
            view.onPopulateAccessibilityEvent(obtain2);
            obtain2.getText().add((CharSequence) new C10972x(1).m17892a(view));
            accessibilityManager.sendAccessibilityEvent(obtain2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f */
    public static C10940f m17772f(View view, C10940f c10940f) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + c10940f + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return AbstractC10912H.m17762b(view, c10940f);
        }
        C11719j c11719j = (C11719j) view.getTag(R.id.tag_on_receive_content_listener);
        InterfaceC10958o interfaceC10958o = f46503d;
        if (c11719j == null) {
            if (view instanceof InterfaceC10958o) {
                interfaceC10958o = (InterfaceC10958o) view;
            }
            return interfaceC10958o.mo16795a(c10940f);
        }
        C10940f m18933a = C11719j.m18933a(view, c10940f);
        if (m18933a == null) {
            return null;
        }
        if (view instanceof InterfaceC10958o) {
            interfaceC10958o = (InterfaceC10958o) view;
        }
        return interfaceC10958o.mo16795a(m18933a);
    }

    /* renamed from: g */
    public static void m17773g(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i8) {
        if (Build.VERSION.SDK_INT >= 29) {
            AbstractC10910F.m17758b(view, context, iArr, attributeSet, typedArray, i8, 0);
        }
    }

    /* renamed from: h */
    public static void m17774h(View view, C10932b c10932b) {
        if (c10932b == null && (m17768b(view) instanceof C10930a)) {
            c10932b = new C10932b();
        }
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
        view.setAccessibilityDelegate(c10932b == null ? null : c10932b.f46547b);
    }

    /* renamed from: i */
    public static void m17775i(View view, CharSequence charSequence) {
        new C10972x(1).m17893b(view, charSequence);
        ViewTreeObserverOnGlobalLayoutListenerC10973y viewTreeObserverOnGlobalLayoutListenerC10973y = f46504e;
        if (charSequence == null) {
            viewTreeObserverOnGlobalLayoutListenerC10973y.f46613m.remove(view);
            view.removeOnAttachStateChangeListener(viewTreeObserverOnGlobalLayoutListenerC10973y);
            view.getViewTreeObserver().removeOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC10973y);
        } else {
            viewTreeObserverOnGlobalLayoutListenerC10973y.f46613m.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(viewTreeObserverOnGlobalLayoutListenerC10973y);
            if (view.isAttachedToWindow()) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC10973y);
            }
        }
    }
}
