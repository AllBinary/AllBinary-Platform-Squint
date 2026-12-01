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
;; package tags

(ns StoreValidationTransformTag (:require-macros [JR]))

(JR/register 'StoreValidationTransformTag 'ValidationTransformTag '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :storeName nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
        (ValidationTransformTag/jinit_0 this) (jinitfields this))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'StoreValidationTransformTag)] (jinit_0 o) o))

    
(defn jm_setStoreName_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :storeName @l_value)
        (JR/invoke (JR/invoke this :jm_getPropertiesHashMap_0) :jm_put_2 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME) (JR/fget this :storeName))))
(JR/signature 'StoreValidationTransformTag :jm_setStoreName_1 "Ljava/lang/String;" 'jm_setStoreName_1)

    
(defn jm_doStartTag_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (try (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAG))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Tag Start" this (JR/fget (JR/fget this :tagStrings) :DO_START_TAG))))
            (JR/jreturn (JR/invoke-super 'ValidationTransformTag this :jm_doStartTag_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/scall 'AbResponseHandler :jm_sendJspTagRedirect_2 (JR/fget this :pageContext) @l_e)
            (JR/jreturn (JR/sget 'StoreValidationTransformTag "SKIP_BODY"))) :else (throw jt))))))))



