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

(ns HelperTag (:require-macros [JR]))

(JR/register 'HelperTag 'PropertiesTag '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :tagHelperFactoryInterface nil)
  (JR/fdefault this :anyType nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_tagHelperFactoryInterface]
  (let [ l_tagHelperFactoryInterface (volatile! p_tagHelperFactoryInterface)]
    (PropertiesTag/jinit_0 this) (jinitfields this)
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAG))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))))
        (JR/fset this :tagHelperFactoryInterface @l_tagHelperFactoryInterface))
  this)

(defn jnew_1 [p_tagHelperFactoryInterface ]
  (let [o (JR/alloc 'HelperTag)] (jinit_1 o p_tagHelperFactoryInterface) o))

    
(defn jm_setHelper_0 [this]
  (let []
        (if (nil? (JR/fget this :anyType))
            (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAG))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Creating TagHelper with: \n") (JR/s (JR/to-string-of (JR/invoke this :jm_getPropertiesHashMap_0)))) this "doStartTag")))
            (JR/fset this :anyType (JR/invoke (JR/fget this :tagHelperFactoryInterface) :jm_getInstance_2 (JR/invoke this :jm_getPropertiesHashMap_0) (JR/fget this :pageContext)))))))

    
(defn jm_getHelper_0 [this]
  (let []
        (JR/fget this :anyType)))

    
(defn jm_doEndTag_0 [this]
  (let []
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAG))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Tag Ended" this "doEndTag")))
        (JR/fset this :anyType nil)
        (JR/invoke-super 'PropertiesTag this :jm_doEndTag_0)))



