package androidx.media3.p232ui;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import p172U1.C4708q0;
import p172U1.C4710r0;
import p172U1.C4720w0;
import p303j.ViewOnClickListenerC8857a;
import p419w3.C11738M;
import p419w3.C11747f;
import p419w3.InterfaceC11737L;

/* loaded from: classes3.dex */
public class TrackSelectionView extends LinearLayout {

    /* renamed from: m */
    public final int f24957m;

    /* renamed from: n */
    public final LayoutInflater f24958n;

    /* renamed from: o */
    public final CheckedTextView f24959o;

    /* renamed from: p */
    public final CheckedTextView f24960p;

    /* renamed from: q */
    public final ViewOnClickListenerC8857a f24961q;

    /* renamed from: r */
    public final ArrayList f24962r;

    /* renamed from: s */
    public final HashMap f24963s;

    /* renamed from: t */
    public boolean f24964t;

    /* renamed from: u */
    public boolean f24965u;

    /* renamed from: v */
    public InterfaceC11737L f24966v;

    /* renamed from: w */
    public CheckedTextView[][] f24967w;

    /* renamed from: x */
    public boolean f24968x;

    public TrackSelectionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        setOrientation(1);
        setSaveFromParentEnabled(false);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.selectableItemBackground});
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        this.f24957m = resourceId;
        obtainStyledAttributes.recycle();
        LayoutInflater from = LayoutInflater.from(context);
        this.f24958n = from;
        ViewOnClickListenerC8857a viewOnClickListenerC8857a = new ViewOnClickListenerC8857a(3, this);
        this.f24961q = viewOnClickListenerC8857a;
        this.f24966v = new C11747f(getResources());
        this.f24962r = new ArrayList();
        this.f24963s = new HashMap();
        CheckedTextView checkedTextView = (CheckedTextView) from.inflate(R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.f24959o = checkedTextView;
        checkedTextView.setBackgroundResource(resourceId);
        checkedTextView.setText(com.frogmode.skeleton.R.string.exo_track_selection_none);
        checkedTextView.setEnabled(false);
        checkedTextView.setFocusable(true);
        checkedTextView.setOnClickListener(viewOnClickListenerC8857a);
        checkedTextView.setVisibility(8);
        addView(checkedTextView);
        addView(from.inflate(com.frogmode.skeleton.R.layout.exo_list_divider, (ViewGroup) this, false));
        CheckedTextView checkedTextView2 = (CheckedTextView) from.inflate(R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.f24960p = checkedTextView2;
        checkedTextView2.setBackgroundResource(resourceId);
        checkedTextView2.setText(com.frogmode.skeleton.R.string.exo_track_selection_auto);
        checkedTextView2.setEnabled(false);
        checkedTextView2.setFocusable(true);
        checkedTextView2.setOnClickListener(viewOnClickListenerC8857a);
        addView(checkedTextView2);
    }

    /* renamed from: a */
    public final void m10611a() {
        this.f24959o.setChecked(this.f24968x);
        boolean z8 = this.f24968x;
        HashMap hashMap = this.f24963s;
        this.f24960p.setChecked(!z8 && hashMap.isEmpty());
        for (int i8 = 0; i8 < this.f24967w.length; i8++) {
            C4710r0 c4710r0 = (C4710r0) hashMap.get(((C4720w0) this.f24962r.get(i8)).f18698b);
            int i9 = 0;
            while (true) {
                CheckedTextView[] checkedTextViewArr = this.f24967w[i8];
                if (i9 < checkedTextViewArr.length) {
                    if (c4710r0 != null) {
                        Object tag = checkedTextViewArr[i9].getTag();
                        tag.getClass();
                        this.f24967w[i8][i9].setChecked(c4710r0.f18497b.contains(Integer.valueOf(((C11738M) tag).f49679b)));
                    } else {
                        checkedTextViewArr[i9].setChecked(false);
                    }
                    i9++;
                }
            }
        }
    }

    /* renamed from: b */
    public final void m10612b() {
        for (int childCount = getChildCount() - 1; childCount >= 3; childCount--) {
            removeViewAt(childCount);
        }
        ArrayList arrayList = this.f24962r;
        boolean isEmpty = arrayList.isEmpty();
        CheckedTextView checkedTextView = this.f24960p;
        CheckedTextView checkedTextView2 = this.f24959o;
        if (isEmpty) {
            checkedTextView2.setEnabled(false);
            checkedTextView.setEnabled(false);
            return;
        }
        checkedTextView2.setEnabled(true);
        checkedTextView.setEnabled(true);
        this.f24967w = new CheckedTextView[arrayList.size()][];
        boolean z8 = this.f24965u && arrayList.size() > 1;
        for (int i8 = 0; i8 < arrayList.size(); i8++) {
            C4720w0 c4720w0 = (C4720w0) arrayList.get(i8);
            boolean z9 = this.f24964t && c4720w0.f18699c;
            CheckedTextView[][] checkedTextViewArr = this.f24967w;
            int i9 = c4720w0.f18697a;
            checkedTextViewArr[i8] = new CheckedTextView[i9];
            C11738M[] c11738mArr = new C11738M[i9];
            for (int i10 = 0; i10 < c4720w0.f18697a; i10++) {
                c11738mArr[i10] = new C11738M(c4720w0, i10);
            }
            for (int i11 = 0; i11 < i9; i11++) {
                LayoutInflater layoutInflater = this.f24958n;
                if (i11 == 0) {
                    addView(layoutInflater.inflate(com.frogmode.skeleton.R.layout.exo_list_divider, (ViewGroup) this, false));
                }
                CheckedTextView checkedTextView3 = (CheckedTextView) layoutInflater.inflate((z9 || z8) ? R.layout.simple_list_item_multiple_choice : R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
                checkedTextView3.setBackgroundResource(this.f24957m);
                InterfaceC11737L interfaceC11737L = this.f24966v;
                C11738M c11738m = c11738mArr[i11];
                checkedTextView3.setText(((C11747f) interfaceC11737L).m18968c(c11738m.f49678a.m7818a(c11738m.f49679b)));
                checkedTextView3.setTag(c11738mArr[i11]);
                if (c4720w0.m7821d(i11, false)) {
                    checkedTextView3.setFocusable(true);
                    checkedTextView3.setOnClickListener(this.f24961q);
                } else {
                    checkedTextView3.setFocusable(false);
                    checkedTextView3.setEnabled(false);
                }
                this.f24967w[i8][i11] = checkedTextView3;
                addView(checkedTextView3);
            }
        }
        m10611a();
    }

    public boolean getIsDisabled() {
        return this.f24968x;
    }

    public Map<C4708q0, C4710r0> getOverrides() {
        return this.f24963s;
    }

    public void setAllowAdaptiveSelections(boolean z8) {
        if (this.f24964t != z8) {
            this.f24964t = z8;
            m10612b();
        }
    }

    public void setAllowMultipleOverrides(boolean z8) {
        if (this.f24965u != z8) {
            this.f24965u = z8;
            if (!z8) {
                HashMap hashMap = this.f24963s;
                if (hashMap.size() > 1) {
                    ArrayList arrayList = this.f24962r;
                    HashMap hashMap2 = new HashMap();
                    for (int i8 = 0; i8 < arrayList.size(); i8++) {
                        C4710r0 c4710r0 = (C4710r0) hashMap.get(((C4720w0) arrayList.get(i8)).f18698b);
                        if (c4710r0 != null && hashMap2.isEmpty()) {
                            hashMap2.put(c4710r0.f18496a, c4710r0);
                        }
                    }
                    hashMap.clear();
                    hashMap.putAll(hashMap2);
                }
            }
            m10612b();
        }
    }

    public void setShowDisableOption(boolean z8) {
        this.f24959o.setVisibility(z8 ? 0 : 8);
    }

    public void setTrackNameProvider(InterfaceC11737L interfaceC11737L) {
        interfaceC11737L.getClass();
        this.f24966v = interfaceC11737L;
        m10612b();
    }
}
