package p394t1;

import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.frogmode.skeleton.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* renamed from: t1.I */
/* loaded from: classes3.dex */
public final class C10913I {

    /* renamed from: d */
    public static final ArrayList f46496d = new ArrayList();

    /* renamed from: a */
    public WeakHashMap f46497a;

    /* renamed from: b */
    public SparseArray f46498b;

    /* renamed from: c */
    public WeakReference f46499c;

    /* renamed from: a */
    public static C10913I m17763a(View view) {
        C10913I c10913i = (C10913I) view.getTag(R.id.tag_unhandled_key_event_manager);
        if (c10913i != null) {
            return c10913i;
        }
        C10913I c10913i2 = new C10913I();
        c10913i2.f46497a = null;
        c10913i2.f46498b = null;
        c10913i2.f46499c = null;
        view.setTag(R.id.tag_unhandled_key_event_manager, c10913i2);
        return c10913i2;
    }

    /* renamed from: b */
    public final boolean m17764b(View view, KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            WeakHashMap weakHashMap = this.f46497a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList arrayList = f46496d;
            if (!arrayList.isEmpty()) {
                synchronized (arrayList) {
                    try {
                        if (this.f46497a == null) {
                            this.f46497a = new WeakHashMap();
                        }
                        for (int size = arrayList.size() - 1; size >= 0; size--) {
                            ArrayList arrayList2 = f46496d;
                            View view2 = (View) ((WeakReference) arrayList2.get(size)).get();
                            if (view2 == null) {
                                arrayList2.remove(size);
                            } else {
                                this.f46497a.put(view2, Boolean.TRUE);
                                for (ViewParent parent = view2.getParent(); parent instanceof View; parent = parent.getParent()) {
                                    this.f46497a.put((View) parent, Boolean.TRUE);
                                }
                            }
                        }
                    } finally {
                    }
                }
            }
        }
        View m17765c = m17765c(view);
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (m17765c != null && !KeyEvent.isModifierKey(keyCode)) {
                if (this.f46498b == null) {
                    this.f46498b = new SparseArray();
                }
                this.f46498b.put(keyCode, new WeakReference(m17765c));
            }
        }
        return m17765c != null;
    }

    /* renamed from: c */
    public final View m17765c(View view) {
        int size;
        WeakHashMap weakHashMap = this.f46497a;
        if (weakHashMap == null || !weakHashMap.containsKey(view)) {
            return null;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View m17765c = m17765c(viewGroup.getChildAt(childCount));
                if (m17765c != null) {
                    return m17765c;
                }
            }
        }
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_unhandled_key_listeners);
        if (arrayList == null || arrayList.size() - 1 < 0) {
            return null;
        }
        arrayList.get(size).getClass();
        throw new ClassCastException();
    }

    /* renamed from: d */
    public final boolean m17766d(KeyEvent keyEvent) {
        WeakReference weakReference;
        ArrayList arrayList;
        int size;
        int indexOfKey;
        WeakReference weakReference2 = this.f46499c;
        if (weakReference2 != null && weakReference2.get() == keyEvent) {
            return false;
        }
        this.f46499c = new WeakReference(keyEvent);
        if (this.f46498b == null) {
            this.f46498b = new SparseArray();
        }
        SparseArray sparseArray = this.f46498b;
        if (keyEvent.getAction() != 1 || (indexOfKey = sparseArray.indexOfKey(keyEvent.getKeyCode())) < 0) {
            weakReference = null;
        } else {
            weakReference = (WeakReference) sparseArray.valueAt(indexOfKey);
            sparseArray.removeAt(indexOfKey);
        }
        if (weakReference == null) {
            weakReference = (WeakReference) sparseArray.get(keyEvent.getKeyCode());
        }
        if (weakReference == null) {
            return false;
        }
        View view = (View) weakReference.get();
        if (view == null || !view.isAttachedToWindow() || (arrayList = (ArrayList) view.getTag(R.id.tag_unhandled_key_listeners)) == null || (size = arrayList.size() - 1) < 0) {
            return true;
        }
        arrayList.get(size).getClass();
        throw new ClassCastException();
    }
}
