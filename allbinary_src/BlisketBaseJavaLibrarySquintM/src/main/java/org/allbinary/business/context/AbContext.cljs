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
;; package org.allbinary.business.context

(ns AbContext (:require-macros [JR]))

(JR/register 'AbContext nil '[])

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
  (JR/fdefault this :pageContext nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_propertiesHashMap p_pageContext]
  (let [ l_propertiesHashMap (volatile! p_propertiesHashMap) l_pageContext (volatile! p_pageContext)]
    nil (jinitfields this)
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Properties HashMap: ") (JR/s (JR/to-string-of @l_propertiesHashMap))) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))))
        (JR/fset this :propertiesHashMap @l_propertiesHashMap)
        (JR/fset this :pageContext @l_pageContext))
  this)

(defn jnew_2 [p_propertiesHashMap p_pageContext ]
  (let [o (JR/alloc 'AbContext)] (jinit_2 o p_propertiesHashMap p_pageContext) o))

    
(defn jm_getWeblisketSession_0 [this]
  (let []
        (WeblisketSession/jnew_2 (JR/fget this :propertiesHashMap) (JR/fget this :pageContext))))

    
(defn jm_getPageContext_0 [this]
  (let []
        (JR/fget this :pageContext)))

    
(defn jm_getPropertiesHashMap_0 [this]
  (let []
        (JR/fget this :propertiesHashMap)))



