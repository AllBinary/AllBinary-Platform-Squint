;;
;; AllBinary Open License Version 1
;; Copyright (c) 2022 AllBinary
;; 
;; By agreeing to this license you and any business entity you represent are
;; legally bound to the AllBinary Open License Version 1 legal agreement.
;; 
;; You may obtain the AllBinary Open License Version 1 legal agreement from
;; AllBinary or the root directory of AllBinary's AllBinary Platform repository.
;; 
;; Created By: Travis Berthelot
;; 
;; Generated Code Do Not Modify
;; package org.allbinary.graphics.displayable.screen

(ns WebCommandProcessor (:require-macros [JR]))

(JR/register 'WebCommandProcessor nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (WebCommandProcessor/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :aboutCommandProcessor nil)
  (JR/fdefault this :WEB_VIEW_ACTIVITY nil)
  (JR/fdefault this :list nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :aboutCommandProcessor (JR/scall 'AboutCommandProcessor :jm_getInstance_0))
    (JR/fset this :WEB_VIEW_ACTIVITY "org.allbinary.android.activity.WebViewActivity")
    (JR/fset this :list (BasicArrayListD/jnew_0))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'WebCommandProcessor)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (WebCommandProcessor/jstatic_instance)))

    
(defn jm_process_3 [this p_midletCommandListener p_command p_canvas]
  (let [ l_midletCommandListener (volatile! p_midletCommandListener) l_command (volatile! p_command) l_canvas (volatile! p_canvas) l_context (volatile! nil) l_intent (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_context (JR/invoke (JR/fget this :aboutCommandProcessor) :jm_getContext_0))
            (vreset! l_intent (Intent/jnew_2 @l_context (JR/invoke (JR/invoke (JR/scall 'TsUtil :jm_getInstance_0) :jm_getClassClassLoader_1 this) :jm_loadClass_1 (JR/fget this :WEB_VIEW_ACTIVITY))))
            (JR/invoke @l_intent :jm_putExtra_2 (JR/fget (JR/fget this :aboutCommandProcessor) :URL) (JR/invoke (JR/fget this :list) :jm_removeAt_1 0))
            (JR/invoke @l_intent :jm_setFlags_1 (JR/sget 'Intent "FLAG_ACTIVITY_NEW_TASK"))
            (JR/invoke @l_context :jm_startActivity_1 @l_intent))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.ClassNotFoundException) (do (vreset! l_e je)
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this "process" @l_e)) :else (throw jt)))))))
(JR/signature 'WebCommandProcessor :jm_process_3 "Ljavax/microedition/lcdui/CommandListener;Ljavax/microedition/lcdui/Command;Ljavax/microedition/lcdui/Canvas;" 'jm_process_3)



