package p394t1;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* renamed from: t1.k */
/* loaded from: classes3.dex */
public final class C10950k {

    /* renamed from: a */
    public ViewParent f46582a;

    /* renamed from: b */
    public ViewParent f46583b;

    /* renamed from: c */
    public final ViewGroup f46584c;

    /* renamed from: d */
    public boolean f46585d;

    /* renamed from: e */
    public int[] f46586e;

    public C10950k(ViewGroup viewGroup) {
        this.f46584c = viewGroup;
    }

    /* renamed from: a */
    public final boolean m17865a(float f8, float f9, boolean z8) {
        ViewParent m17869e;
        if (this.f46585d && (m17869e = m17869e(0)) != null) {
            try {
                return m17869e.onNestedFling(this.f46584c, f8, f9, z8);
            } catch (AbstractMethodError e3) {
                Log.e("ViewParentCompat", "ViewParent " + m17869e + " does not implement interface method onNestedFling", e3);
            }
        }
        return false;
    }

    /* renamed from: b */
    public final boolean m17866b(float f8, float f9) {
        ViewParent m17869e;
        if (this.f46585d && (m17869e = m17869e(0)) != null) {
            try {
                return m17869e.onNestedPreFling(this.f46584c, f8, f9);
            } catch (AbstractMethodError e3) {
                Log.e("ViewParentCompat", "ViewParent " + m17869e + " does not implement interface method onNestedPreFling", e3);
            }
        }
        return false;
    }

    /* renamed from: c */
    public final boolean m17867c(int i8, int i9, int i10, int[] iArr, int[] iArr2) {
        ViewParent m17869e;
        int i11;
        int i12;
        if (!this.f46585d || (m17869e = m17869e(i10)) == null) {
            return false;
        }
        if (i8 == 0 && i9 == 0) {
            if (iArr2 == null) {
                return false;
            }
            iArr2[0] = 0;
            iArr2[1] = 0;
            return false;
        }
        ViewGroup viewGroup = this.f46584c;
        if (iArr2 != null) {
            viewGroup.getLocationInWindow(iArr2);
            i11 = iArr2[0];
            i12 = iArr2[1];
        } else {
            i11 = 0;
            i12 = 0;
        }
        if (iArr == null) {
            if (this.f46586e == null) {
                this.f46586e = new int[2];
            }
            iArr = this.f46586e;
        }
        iArr[0] = 0;
        iArr[1] = 0;
        if (m17869e instanceof InterfaceC10952l) {
            ((InterfaceC10952l) m17869e).mo10135h(i8, i9, i10, iArr);
        } else if (i10 == 0) {
            try {
                m17869e.onNestedPreScroll(viewGroup, i8, i9, iArr);
            } catch (AbstractMethodError e3) {
                Log.e("ViewParentCompat", "ViewParent " + m17869e + " does not implement interface method onNestedPreScroll", e3);
            }
        }
        if (iArr2 != null) {
            viewGroup.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i11;
            iArr2[1] = iArr2[1] - i12;
        }
        return (iArr[0] == 0 && iArr[1] == 0) ? false : true;
    }

    /* renamed from: d */
    public final boolean m17868d(int i8, int i9, int i10, int i11, int[] iArr, int i12, int[] iArr2) {
        ViewParent m17869e;
        int i13;
        int i14;
        int[] iArr3;
        if (this.f46585d && (m17869e = m17869e(i12)) != null) {
            if (i8 != 0 || i9 != 0 || i10 != 0 || i11 != 0) {
                ViewGroup viewGroup = this.f46584c;
                if (iArr != null) {
                    viewGroup.getLocationInWindow(iArr);
                    i13 = iArr[0];
                    i14 = iArr[1];
                } else {
                    i13 = 0;
                    i14 = 0;
                }
                if (iArr2 == null) {
                    if (this.f46586e == null) {
                        this.f46586e = new int[2];
                    }
                    int[] iArr4 = this.f46586e;
                    iArr4[0] = 0;
                    iArr4[1] = 0;
                    iArr3 = iArr4;
                } else {
                    iArr3 = iArr2;
                }
                if (m17869e instanceof InterfaceC10954m) {
                    ((InterfaceC10954m) m17869e).mo10133f(viewGroup, i8, i9, i10, i11, i12, iArr3);
                } else {
                    iArr3[0] = iArr3[0] + i10;
                    iArr3[1] = iArr3[1] + i11;
                    if (m17869e instanceof InterfaceC10952l) {
                        ((InterfaceC10952l) m17869e).mo10130b(viewGroup, i8, i9, i10, i11, i12);
                    } else if (i12 == 0) {
                        try {
                            m17869e.onNestedScroll(viewGroup, i8, i9, i10, i11);
                        } catch (AbstractMethodError e3) {
                            Log.e("ViewParentCompat", "ViewParent " + m17869e + " does not implement interface method onNestedScroll", e3);
                        }
                    }
                }
                if (iArr != null) {
                    viewGroup.getLocationInWindow(iArr);
                    iArr[0] = iArr[0] - i13;
                    iArr[1] = iArr[1] - i14;
                }
                return true;
            }
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
                return false;
            }
        }
        return false;
    }

    /* renamed from: e */
    public final ViewParent m17869e(int i8) {
        if (i8 == 0) {
            return this.f46582a;
        }
        if (i8 != 1) {
            return null;
        }
        return this.f46583b;
    }

    /* renamed from: f */
    public final boolean m17870f(int i8) {
        return m17869e(i8) != null;
    }

    /* renamed from: g */
    public final boolean m17871g(int i8, int i9) {
        boolean onStartNestedScroll;
        if (!m17870f(i9)) {
            if (this.f46585d) {
                View view = this.f46584c;
                View view2 = view;
                for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                    boolean z8 = parent instanceof InterfaceC10952l;
                    if (z8) {
                        onStartNestedScroll = ((InterfaceC10952l) parent).mo10136i(view2, view, i8, i9);
                    } else {
                        if (i9 == 0) {
                            try {
                                onStartNestedScroll = parent.onStartNestedScroll(view2, view, i8);
                            } catch (AbstractMethodError e3) {
                                Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onStartNestedScroll", e3);
                            }
                        }
                        onStartNestedScroll = false;
                    }
                    if (onStartNestedScroll) {
                        if (i9 == 0) {
                            this.f46582a = parent;
                        } else if (i9 == 1) {
                            this.f46583b = parent;
                        }
                        if (z8) {
                            ((InterfaceC10952l) parent).mo10129a(view2, view, i8, i9);
                        } else if (i9 == 0) {
                            try {
                                parent.onNestedScrollAccepted(view2, view, i8);
                            } catch (AbstractMethodError e8) {
                                Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onNestedScrollAccepted", e8);
                            }
                        }
                    } else {
                        if (parent instanceof View) {
                            view2 = parent;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* renamed from: h */
    public final void m17872h(int i8) {
        ViewParent m17869e = m17869e(i8);
        if (m17869e != null) {
            boolean z8 = m17869e instanceof InterfaceC10952l;
            ViewGroup viewGroup = this.f46584c;
            if (z8) {
                ((InterfaceC10952l) m17869e).mo10131c(viewGroup, i8);
            } else if (i8 == 0) {
                try {
                    m17869e.onStopNestedScroll(viewGroup);
                } catch (AbstractMethodError e3) {
                    Log.e("ViewParentCompat", "ViewParent " + m17869e + " does not implement interface method onStopNestedScroll", e3);
                }
            }
            if (i8 == 0) {
                this.f46582a = null;
            } else {
                if (i8 != 1) {
                    return;
                }
                this.f46583b = null;
            }
        }
    }
}
