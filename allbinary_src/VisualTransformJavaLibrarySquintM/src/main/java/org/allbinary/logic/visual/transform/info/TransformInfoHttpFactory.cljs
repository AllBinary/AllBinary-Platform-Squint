;;
;; AllBinary Open License Version 1
;; Copyright (c) 2011 AllBinary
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
;; package org.allbinary.logic.visual.transform.info

(ns TransformInfoHttpFactory (:require-macros [JR]))

(JR/register 'TransformInfoHttpFactory nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'TransformInfoHttpFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_2 [p_propertiesHashMap p_pageContext]
  (let [this nil l_propertiesHashMap (volatile! p_propertiesHashMap) l_pageContext (volatile! p_pageContext) l_logUtil (volatile! nil) l_weblisketSession (volatile! nil) l_storeFrontInterface (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)](JR/method
        (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
        (try (do
            (vreset! l_weblisketSession (WeblisketSession/jnew_2 @l_propertiesHashMap @l_pageContext))
            (if (not (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 (JR/invoke @l_weblisketSession :jm_getStoreName_0)))
                (do
                (vreset! l_storeFrontInterface (JR/scall 'StoreFrontFactory :jm_getInstance_1 (JR/invoke @l_weblisketSession :jm_getStoreName_0)))
                (if (some? @l_storeFrontInterface)
                    (do
                    (JR/jreturn (TransformInfoHttpStore/jnew_3 @l_storeFrontInterface @l_propertiesHashMap @l_pageContext)))
                    (do
                    (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s "No StoreFront with: ") (JR/s (JR/invoke @l_weblisketSession :jm_getStoreName_0))))))))
                (do
                (JR/jreturn (TransformInfoHttpContext/jnew_2 @l_propertiesHashMap @l_pageContext)))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERFACTORYERROR))
                (do
                (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
                (JR/invoke @l_logUtil :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) "TransformInfoFactory" (JR/fget @l_commonStrings :GET_INSTANCE) @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))))



