;; Generated Code Do Not Modify
;; package org.allbinary.android

(ns ToastUtil (:require-macros [JR]))

(JR/register 'ToastUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (ToastUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'ToastUtil)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (ToastUtil/jstatic_instance)))

    
(defn jm_makeToast_4 [this p_view p_context p_message p_time]
  (let [ l_view (volatile! p_view) l_context (volatile! p_context) l_message (volatile! p_message) l_time (volatile! p_time)]
        (JR/invoke @l_view :jm_post_1 (ToastUtil_MakeToast/jnew_3 @l_context @l_message @l_time))))
(JR/signature 'ToastUtil :jm_makeToast_4 "Landroid/view/View;Landroid/content/Context;Ljava/lang/String;I" 'jm_makeToast_4)


;;A member class instead of a local class using the method parameters since most of the converted languages do not have local classes.
(ns ToastUtil_MakeToast (:require-macros [JR]))

(JR/register 'ToastUtil_MakeToast nil '[java.lang.Runnable])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :context nil)
  (JR/fdefault this :string nil)
  (JR/fdefault this :time 0)
  this)

        
(defn jinit_3 [this p_context p_string p_time]
  (let [ l_context (volatile! p_context) l_string (volatile! p_string) l_time (volatile! p_time)]
    nil (jinitfields this)
            (JR/fset this :context @l_context)
            (JR/fset this :string @l_string)
            (JR/fset this :time @l_time))
  this)

(defn jnew_3 [p_context p_string p_time ]
  (let [o (JR/alloc 'ToastUtil_MakeToast)] (jinit_3 o p_context p_string p_time) o))

        
(defn jm_run_0 [this]
  (let [ l_logUtil (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)]
            (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
            (try (do
                (JR/invoke (JR/scall 'Toast :jm_makeText_3 (JR/fget this :context) (JR/fget this :string) (JR/fget this :time)) :jm_show_0))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
                (JR/invoke @l_logUtil :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this (JR/fget @l_commonStrings :RUN) @l_e)) :else (throw jt)))))))



