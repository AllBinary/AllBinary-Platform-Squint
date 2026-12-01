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
;; package org.allbinary.logic.visual.transform.data

(ns TransformStoreDocument (:require-macros [JR]))

(JR/register 'TransformStoreDocument 'TransformHttpRequestDocument '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_pageContext p_weblisketSession]
  (let [ l_pageContext (volatile! p_pageContext) l_weblisketSession (volatile! p_weblisketSession) l_storeName (volatile! nil) l_e (volatile! nil)]
        (TransformHttpRequestDocument/jinit_2 this @l_pageContext @l_weblisketSession) (jinitfields this)
        (try (do
            (vreset! l_storeName (JR/invoke @l_weblisketSession :jm_getStoreName_0))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Using Session StoreName: ") (JR/s @l_storeName)) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))))
            (JR/invoke (JR/invoke this :jm_getBaseNode_0) :jm_appendChild_1 (JR/invoke (JR/scall 'StoreFrontViewFactory :jm_getInstance_1 @l_storeName) :jm_toXmlNode_1 (JR/invoke this :jm_getDoc_0)))
            (JR/invoke (JR/invoke this :jm_getBaseNode_0) :jm_appendChild_1 (JR/invoke (RequestParams/jnew_1 (JR/invoke @l_pageContext :jm_getRequest_0)) :jm_toXmlNode_1 (JR/invoke this :jm_getDoc_0))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEWERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR) @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))
  this)

(defn jnew_2 [p_pageContext p_weblisketSession ]
  (let [o (JR/alloc 'TransformStoreDocument)] (jinit_2 o p_pageContext p_weblisketSession) o))

    
(defn jinit_1 [this p_searchRequest]
  (let [ l_searchRequest (volatile! p_searchRequest) l_e (volatile! nil)]
        (TransformHttpRequestDocument/jinit_1 this @l_searchRequest) (jinitfields this)
        (try (do
            (JR/invoke (JR/invoke this :jm_getBaseNode_0) :jm_appendChild_1 (JR/invoke (JR/scall 'StoreFrontViewFactory :jm_getInstance_1 (JR/invoke (JR/invoke @l_searchRequest :jm_getStoreFront_0) :jm_getName_0)) :jm_toXmlNode_1 (JR/invoke this :jm_getDoc_0)))
            (JR/invoke (JR/invoke this :jm_getBaseNode_0) :jm_appendChild_1 (JR/invoke (JR/invoke @l_searchRequest :jm_getParams_0) :jm_getParamsNode_1 (JR/invoke this :jm_getDoc_0))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEWERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR) @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))
  this)

(defn jnew_1 [p_searchRequest ]
  (let [o (JR/alloc 'TransformStoreDocument)] (jinit_1 o p_searchRequest) o))



