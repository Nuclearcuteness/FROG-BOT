package androidx.mediarouter.app;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import p436y3.C12066A;

/* renamed from: androidx.mediarouter.app.j */
/* loaded from: classes3.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC6260j implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: m */
    public final /* synthetic */ boolean f25147m;

    /* renamed from: n */
    public final /* synthetic */ DialogC6269s f25148n;

    public ViewTreeObserverOnGlobalLayoutListenerC6260j(DialogC6269s dialogC6269s, boolean z8) {
        this.f25148n = dialogC6269s;
        this.f25147m = z8;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int i8;
        HashMap hashMap;
        HashMap hashMap2;
        Bitmap bitmap;
        DialogC6269s dialogC6269s = this.f25148n;
        dialogC6269s.f25181F.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        if (dialogC6269s.f25219r0) {
            dialogC6269s.f25221s0 = true;
            return;
        }
        int i9 = dialogC6269s.f25188M.getLayoutParams().height;
        DialogC6269s.m10669q(dialogC6269s.f25188M, -1);
        dialogC6269s.m10682w(dialogC6269s.m10671k());
        View decorView = dialogC6269s.getWindow().getDecorView();
        decorView.measure(View.MeasureSpec.makeMeasureSpec(dialogC6269s.getWindow().getAttributes().width, 1073741824), 0);
        DialogC6269s.m10669q(dialogC6269s.f25188M, i9);
        if (!(dialogC6269s.f25182G.getDrawable() instanceof BitmapDrawable) || (bitmap = ((BitmapDrawable) dialogC6269s.f25182G.getDrawable()).getBitmap()) == null) {
            i8 = 0;
        } else {
            i8 = dialogC6269s.m10674n(bitmap.getWidth(), bitmap.getHeight());
            dialogC6269s.f25182G.setScaleType(bitmap.getWidth() >= bitmap.getHeight() ? ImageView.ScaleType.FIT_XY : ImageView.ScaleType.FIT_CENTER);
        }
        int m10675o = dialogC6269s.m10675o(dialogC6269s.m10671k());
        int size = dialogC6269s.f25194S.size();
        boolean m10676p = dialogC6269s.m10676p();
        C12066A c12066a = dialogC6269s.f25224u;
        int size2 = m10676p ? Collections.unmodifiableList(c12066a.f50927u).size() * dialogC6269s.f25202a0 : 0;
        if (size > 0) {
            size2 += dialogC6269s.f25204c0;
        }
        int min = Math.min(size2, dialogC6269s.f25203b0);
        if (!dialogC6269s.f25218q0) {
            min = 0;
        }
        int max = Math.max(i8, min) + m10675o;
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        int height = rect.height() - (dialogC6269s.f25180E.getMeasuredHeight() - dialogC6269s.f25181F.getMeasuredHeight());
        if (i8 <= 0 || max > height) {
            if (dialogC6269s.f25188M.getMeasuredHeight() + dialogC6269s.f25192Q.getLayoutParams().height >= dialogC6269s.f25181F.getMeasuredHeight()) {
                dialogC6269s.f25182G.setVisibility(8);
            }
            max = min + m10675o;
            i8 = 0;
        } else {
            dialogC6269s.f25182G.setVisibility(0);
            DialogC6269s.m10669q(dialogC6269s.f25182G, i8);
        }
        if (!dialogC6269s.m10671k() || max > height) {
            dialogC6269s.f25189N.setVisibility(8);
        } else {
            dialogC6269s.f25189N.setVisibility(0);
        }
        dialogC6269s.m10682w(dialogC6269s.f25189N.getVisibility() == 0);
        int m10675o2 = dialogC6269s.m10675o(dialogC6269s.f25189N.getVisibility() == 0);
        int max2 = Math.max(i8, min) + m10675o2;
        if (max2 > height) {
            min -= max2 - height;
        } else {
            height = max2;
        }
        dialogC6269s.f25188M.clearAnimation();
        dialogC6269s.f25192Q.clearAnimation();
        dialogC6269s.f25181F.clearAnimation();
        boolean z8 = this.f25147m;
        if (z8) {
            dialogC6269s.m10670j(dialogC6269s.f25188M, m10675o2);
            dialogC6269s.m10670j(dialogC6269s.f25192Q, min);
            dialogC6269s.m10670j(dialogC6269s.f25181F, height);
        } else {
            DialogC6269s.m10669q(dialogC6269s.f25188M, m10675o2);
            DialogC6269s.m10669q(dialogC6269s.f25192Q, min);
            DialogC6269s.m10669q(dialogC6269s.f25181F, height);
        }
        DialogC6269s.m10669q(dialogC6269s.f25179D, rect.height());
        List unmodifiableList = Collections.unmodifiableList(c12066a.f50927u);
        if (unmodifiableList.isEmpty()) {
            dialogC6269s.f25194S.clear();
            dialogC6269s.f25193R.notifyDataSetChanged();
            return;
        }
        if (new HashSet(dialogC6269s.f25194S).equals(new HashSet(unmodifiableList))) {
            dialogC6269s.f25193R.notifyDataSetChanged();
            return;
        }
        if (z8) {
            OverlayListView overlayListView = dialogC6269s.f25192Q;
            C6268r c6268r = dialogC6269s.f25193R;
            hashMap = new HashMap();
            int firstVisiblePosition = overlayListView.getFirstVisiblePosition();
            for (int i10 = 0; i10 < overlayListView.getChildCount(); i10++) {
                Object item = c6268r.getItem(firstVisiblePosition + i10);
                View childAt = overlayListView.getChildAt(i10);
                hashMap.put(item, new Rect(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()));
            }
        } else {
            hashMap = null;
        }
        if (z8) {
            OverlayListView overlayListView2 = dialogC6269s.f25192Q;
            C6268r c6268r2 = dialogC6269s.f25193R;
            hashMap2 = new HashMap();
            int firstVisiblePosition2 = overlayListView2.getFirstVisiblePosition();
            for (int i11 = 0; i11 < overlayListView2.getChildCount(); i11++) {
                Object item2 = c6268r2.getItem(firstVisiblePosition2 + i11);
                View childAt2 = overlayListView2.getChildAt(i11);
                Bitmap createBitmap = Bitmap.createBitmap(childAt2.getWidth(), childAt2.getHeight(), Bitmap.Config.ARGB_8888);
                childAt2.draw(new Canvas(createBitmap));
                hashMap2.put(item2, new BitmapDrawable(dialogC6269s.f25226v.getResources(), createBitmap));
            }
        } else {
            hashMap2 = null;
        }
        ArrayList arrayList = dialogC6269s.f25194S;
        HashSet hashSet = new HashSet(unmodifiableList);
        hashSet.removeAll(arrayList);
        dialogC6269s.f25195T = hashSet;
        HashSet hashSet2 = new HashSet(dialogC6269s.f25194S);
        hashSet2.removeAll(unmodifiableList);
        dialogC6269s.f25196U = hashSet2;
        dialogC6269s.f25194S.addAll(0, dialogC6269s.f25195T);
        dialogC6269s.f25194S.removeAll(dialogC6269s.f25196U);
        dialogC6269s.f25193R.notifyDataSetChanged();
        if (z8 && dialogC6269s.f25218q0) {
            if (dialogC6269s.f25196U.size() + dialogC6269s.f25195T.size() > 0) {
                dialogC6269s.f25192Q.setEnabled(false);
                dialogC6269s.f25192Q.requestLayout();
                dialogC6269s.f25219r0 = true;
                dialogC6269s.f25192Q.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC6262l(dialogC6269s, hashMap, hashMap2));
                return;
            }
        }
        dialogC6269s.f25195T = null;
        dialogC6269s.f25196U = null;
    }
}
