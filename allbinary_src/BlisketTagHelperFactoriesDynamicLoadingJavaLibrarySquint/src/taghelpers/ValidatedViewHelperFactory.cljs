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
;; package taghelpers

(ns ValidatedViewHelperFactory (:require-macros [JR]))

(JR/register 'ValidatedViewHelperFactory nil '[TagHelperFactoryInterface])

(def jsv_CLASSNAME (atom nil))
(def jsv_FACTORYNAME (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_CLASSNAME [] (JR/ensure-init jclinit-state jclinit) @jsv_CLASSNAME)
(defn jstatic_set_CLASSNAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_CLASSNAME v))
(defn jstatic_FACTORYNAME [] (JR/ensure-init jclinit-state jclinit) @jsv_FACTORYNAME)
(defn jstatic_set_FACTORYNAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_FACTORYNAME v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_CLASSNAME "taghelpers.ValidationViewHelper")
    (reset! jsv_FACTORYNAME "taghelpers.ValidationViewHelperFactory")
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
  (let [o (JR/alloc 'ValidatedViewHelperFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_2 [this p_hashMap p_pageContext]
  (let [ l_hashMap (volatile! p_hashMap) l_pageContext (volatile! p_pageContext)]
        (JR/scall 'HelperFactory :jm_getInstance_4 (ValidatedViewHelperFactory/jstatic_FACTORYNAME) (ValidatedViewHelperFactory/jstatic_CLASSNAME) @l_hashMap @l_pageContext)))
(JR/signature 'ValidatedViewHelperFactory :jm_getInstance_2 "Ljava/util/HashMap;Ljavax/servlet/jsp/PageContext;" 'jm_getInstance_2)



