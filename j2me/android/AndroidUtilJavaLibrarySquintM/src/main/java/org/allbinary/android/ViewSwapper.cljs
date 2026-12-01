;; Generated Code Do Not Modify
;; package org.allbinary.android

(ns ViewSwapper (:require-macros [JR]))

(JR/register 'ViewSwapper nil '[])

(def jsv_NULL_VIEW_ARRAY (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NULL_VIEW_ARRAY [] (JR/ensure-init jclinit-state jclinit) @jsv_NULL_VIEW_ARRAY)
(defn jstatic_set_NULL_VIEW_ARRAY [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NULL_VIEW_ARRAY v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NULL_VIEW_ARRAY (JR/anew "Object" 1 0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :rootViewId 0)
  (JR/fdefault this :activity nil)
  (JR/fdefault this :currentMainViewId 0)
  (JR/fdefault this :mainViewArray nil)
  (JR/fdefault this :topViewArray nil)
    (JR/fset this :currentMainViewId (int (JR/unchecked-negate (JR/c2i 1))))
    (JR/fset this :mainViewArray (ViewSwapper/jstatic_NULL_VIEW_ARRAY))
    (JR/fset this :topViewArray (ViewSwapper/jstatic_NULL_VIEW_ARRAY))
  this)

    
(defn jinit_2 [this p_activity p_rootViewId]
  (let [ l_activity (volatile! p_activity) l_rootViewId (volatile! p_rootViewId)]
    nil (jinitfields this)
        (JR/fset this :activity @l_activity)
        (JR/fset this :rootViewId @l_rootViewId))
  this)

(defn jnew_2 [p_activity p_rootViewId ]
  (let [o (JR/alloc 'ViewSwapper)] (jinit_2 o p_activity p_rootViewId) o))

    
(defn jm_setMainViews_1 [this p_viewArray]
  (let [ l_viewArray (volatile! p_viewArray)]
        (JR/fset this :mainViewArray @l_viewArray)))
(JR/signature 'ViewSwapper :jm_setMainViews_1 "[Landroid/view/View;" 'jm_setMainViews_1)

    
(defn jm_setTopViewArray_1 [this p_topViewArray]
  (let [ l_topViewArray (volatile! p_topViewArray)]
        (JR/fset this :topViewArray @l_topViewArray)))
(JR/signature 'ViewSwapper :jm_setTopViewArray_1 "[Landroid/view/View;" 'jm_setTopViewArray_1)

    
(defn jm_setMainView_1 [this p_id]
  (let [ l_id (volatile! p_id) l_viewGroup (volatile! nil) l_index (volatile! nil)]
        (vreset! l_viewGroup (JR/invoke (JR/fget this :activity) :jm_findViewById_1 (JR/fget this :rootViewId)))
        (if (not (== @l_id (JR/fget this :currentMainViewId)))
            (do
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index (JR/alen (JR/fget this :topViewArray))) (do (JR/vinc l_index 1 :int false))
                (JR/invoke @l_viewGroup :jm_removeView_1 (JR/aget* (JR/fget this :topViewArray) @l_index))))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index (JR/alen (JR/fget this :mainViewArray))) (do (JR/vinc l_index 1 :int false))
                (if (not (JR/eq @l_id (JR/invoke (JR/aget* (JR/fget this :mainViewArray) @l_index) :jm_getId_0)))
                    (do
                    (JR/invoke @l_viewGroup :jm_removeView_1 (JR/aget* (JR/fget this :mainViewArray) @l_index))))))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index (JR/alen (JR/fget this :mainViewArray))) (do (JR/vinc l_index 1 :int false))
                (if (JR/eq @l_id (JR/invoke (JR/aget* (JR/fget this :mainViewArray) @l_index) :jm_getId_0))
                    (do
                    (JR/invoke @l_viewGroup :jm_addView_1 (JR/aget* (JR/fget this :mainViewArray) @l_index))
                    (JR/fset this :currentMainViewId @l_id)))))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index (JR/alen (JR/fget this :topViewArray))) (do (JR/vinc l_index 1 :int false))
                (JR/invoke @l_viewGroup :jm_addView_1 (JR/aget* (JR/fget this :topViewArray) @l_index))))))))
(JR/signature 'ViewSwapper :jm_setMainView_1 "I" 'jm_setMainView_1)



