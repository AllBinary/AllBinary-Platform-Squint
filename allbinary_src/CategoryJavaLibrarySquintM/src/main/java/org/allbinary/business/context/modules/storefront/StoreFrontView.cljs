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
;; package org.allbinary.business.context.modules.storefront

(ns StoreFrontView (:require-macros [JR]))

(JR/register 'StoreFrontView nil '[DomNodeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :storeFrontInterface nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_storeFrontInterface]
  (let [ l_storeFrontInterface (volatile! p_storeFrontInterface) l_commonStrings (volatile! nil)]
    nil (jinitfields this)
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Constructing: StoreFrontView for: ") (JR/s (JR/invoke @l_storeFrontInterface :jm_getName_0))) this (JR/fget @l_commonStrings :GET_INSTANCE))))
        (JR/fset this :storeFrontInterface @l_storeFrontInterface))
  this)

(defn jnew_1 [p_storeFrontInterface ]
  (let [o (JR/alloc 'StoreFrontView)] (jinit_1 o p_storeFrontInterface) o))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_hashMap (volatile! nil) l_storeFrontData (volatile! nil) l_node (volatile! nil)]
        (vreset! l_hashMap (JR/invoke (JR/fget this :storeFrontInterface) :jm_toHashMap_0))
        (vreset! l_storeFrontData (JR/scall 'StoreFrontData :jm_getInstance_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget @l_storeFrontData :CURRENTHOMEHOSTNAME) (JR/invoke (JR/fget this :storeFrontInterface) :jm_getCurrentHomeHostName_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget @l_storeFrontData :CURRENTHOMEHOSTNAMEPATH) (JR/invoke (JR/fget this :storeFrontInterface) :jm_getCurrentHomeHostNamePath_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget @l_storeFrontData :CURRENTHOSTNAME) (JR/invoke (JR/fget this :storeFrontInterface) :jm_getCurrentHostName_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget @l_storeFrontData :CURRENTHOSTNAMEPATH) (JR/invoke (JR/fget this :storeFrontInterface) :jm_getCurrentHostNamePath_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'BasketData "NAME") (JR/invoke (JR/fget this :storeFrontInterface) :jm_getBasketName_0))
        (vreset! l_node (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/fget @l_storeFrontData :NAME) @l_hashMap))
        @l_node))
(JR/signature 'StoreFrontView :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)



