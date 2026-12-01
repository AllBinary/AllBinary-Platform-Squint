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
;; package workflows.template.data

(ns Properties (:require-macros [JR]))

(JR/register 'Properties nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :propertiesHashMap nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAG))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Start/Tag" this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))))
        (JR/fset this :propertiesHashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'Properties)] (jinit_0 o) o))

    
(defn jm_getPropertiesHashMap_0 [this]
  (let []
        (JR/fget this :propertiesHashMap)))

    
(defn jm_doEndTag_0 [this]
  (let []
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAG))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Tag Ended" this "doEndTag")))
        (JR/fset this :propertiesHashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        javax.servlet.jsp.tagext.TagSupport/EVAL_PAGE))



