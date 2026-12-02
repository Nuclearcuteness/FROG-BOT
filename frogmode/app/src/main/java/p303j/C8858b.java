package p303j;

import android.view.View;
import android.widget.AbsListView;

/* renamed from: j.b */
/* loaded from: classes3.dex */
public final class C8858b implements AbsListView.OnScrollListener {

    /* renamed from: a */
    public final /* synthetic */ View f37030a;

    /* renamed from: b */
    public final /* synthetic */ View f37031b;

    public C8858b(View view, View view2) {
        this.f37030a = view;
        this.f37031b = view2;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i8, int i9, int i10) {
        C8862f.m14697b(absListView, this.f37030a, this.f37031b);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i8) {
    }
}
