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
;; package admin.taghelpers

(ns BasicTextEmailHelper (:require-macros [JR]))

(JR/register 'BasicTextEmailHelper 'TagHelper '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :abeClientInformation nil)
  (JR/fdefault this :hashMap nil)
  (JR/fdefault this :pageContext nil)
    (JR/fset this :abeClientInformation (JR/scall 'ServiceClientInformationInterfaceFactory :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_hashMap p_pageContext]
  (let [ l_hashMap (volatile! p_hashMap) l_pageContext (volatile! p_pageContext)]
    (TagHelper/jinit_0 this) (jinitfields this)
        (JR/fset this :pageContext @l_pageContext)
        (JR/fset this :hashMap @l_hashMap))
  this)

(defn jnew_2 [p_hashMap p_pageContext ]
  (let [o (JR/alloc 'BasicTextEmailHelper)] (jinit_2 o p_hashMap p_pageContext) o))

    
(defn jm_send_0 [this]
  (let [ l_adminEmailSubject (volatile! nil) l_adminEmailTextBody (volatile! nil) l_adminBasicEmailInfo (volatile! nil) l_adminEmailInfo (volatile! nil) l_adminUserEmailEventHandler (volatile! nil)]
        (vreset! l_adminEmailSubject (JR/invoke (JR/fget this :hashMap) :jm_get_1 "Subject"))
        (vreset! l_adminEmailTextBody (JR/invoke (JR/fget this :hashMap) :jm_get_1 "Body"))
        (vreset! l_adminBasicEmailInfo (AdminEmailInfo/jnew_2 @l_adminEmailSubject @l_adminEmailTextBody))
        (vreset! l_adminEmailInfo (EmailInfo/jnew_1 @l_adminBasicEmailInfo))
        (vreset! l_adminUserEmailEventHandler (JR/invoke (JR/scall 'AdminUserEmailEventHandlerSingletons :jm_getInstance_0) :jm_getInstance_2 (JR/fget this :abeClientInformation) (JR/sget 'UserEmailEventNameData "INSTALLER")))
        (JR/invoke @l_adminUserEmailEventHandler :jm_receiveEmailInfo_2 (JR/sget 'UserEmailEventNameData "INSTALLER") @l_adminEmailInfo)))



