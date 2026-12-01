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

(ns StaticPagesRequestHelper (:require-macros [JR]))

(JR/register 'StaticPagesRequestHelper 'AbContext '[TagHelperInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :abeClientInformation nil)
  (JR/fdefault this :request nil)
  (JR/fdefault this :storeName nil)
  (JR/fdefault this :searchParams nil)
  (JR/fdefault this :xslFile nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :abeClientInformation (JR/scall 'ServiceClientInformationInterfaceFactory :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_propertiesHashMap p_pageContext]
  (let [ l_propertiesHashMap (volatile! p_propertiesHashMap) l_pageContext (volatile! p_pageContext)]
        (AbContext/jinit_2 this @l_propertiesHashMap @l_pageContext) (jinitfields this)
        (JR/fset this :request (JR/invoke @l_pageContext :jm_getRequest_0))
        (JR/fset this :xslFile (JR/invoke @l_propertiesHashMap :jm_get_1 (JR/fget (JR/scall 'TransformInfoData :jm_getInstance_0) :TEMPLATEFILENAME)))
        (JR/invoke this :jm_getFormData_0))
  this)

(defn jnew_2 [p_propertiesHashMap p_pageContext ]
  (let [o (JR/alloc 'StaticPagesRequestHelper)] (jinit_2 o p_propertiesHashMap p_pageContext) o))

    
(defn jm_getFormData_0 [this]
  (let []
        (JR/fset this :storeName (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME)))
        (JR/fset this :searchParams (SearchParams/jnew_1 (JR/fget this :request)))))

    
(defn jm_email_0 [this]
  (let [ l_storeFrontInterface (volatile! nil) l_adminEmailSubject (volatile! nil) l_adminEmailTextBody (volatile! nil) l_adminBasicEmailInfo (volatile! nil) l_storeAdminBasicEmailInfo (volatile! nil) l_storeAdminEmailInfo (volatile! nil) l_adminEmailInfo (volatile! nil) l_adminUserEmailEventHandler (volatile! nil) l_storeAdminUserEmailEventHandler (volatile! nil) l_e (volatile! nil)]
        (try (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :EMAILLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Generated Static Pages Notification Email" this "email")))
            (vreset! l_storeFrontInterface (JR/scall 'StoreFrontFactory :jm_getInstance_1 (JR/fget this :storeName)))
            (vreset! l_adminEmailSubject "Generated Static Pages Email Notification")
            (vreset! l_adminEmailTextBody (str (JR/s "Generated static pages for store: ") (JR/s (JR/fget this :storeName))))
            (vreset! l_adminBasicEmailInfo (AdminEmailInfo/jnew_2 @l_adminEmailSubject @l_adminEmailTextBody))
            (vreset! l_storeAdminBasicEmailInfo (StoreEmailInfo/jnew_3 @l_storeFrontInterface @l_adminEmailSubject @l_adminEmailTextBody))
            (vreset! l_storeAdminEmailInfo (EmailInfo/jnew_1 @l_storeAdminBasicEmailInfo))
            (vreset! l_adminEmailInfo (EmailInfo/jnew_1 @l_adminBasicEmailInfo))
            (vreset! l_adminUserEmailEventHandler (JR/invoke (JR/scall 'AdminUserEmailEventHandlerSingletons :jm_getInstance_0) :jm_getInstance_2 (JR/fget this :abeClientInformation) (JR/sget 'UserEmailEventNameData "STOREGENERATINGSTATICPAGES")))
            (vreset! l_storeAdminUserEmailEventHandler (JR/invoke (JR/scall 'StoreAdminUserEmailEventHandlerSingletons :jm_getInstance_0) :jm_getInstance_3 (JR/sget 'UserEmailEventNameData "STOREGENERATINGSTATICPAGES") (JR/fget this :abeClientInformation) @l_storeFrontInterface))
            (JR/invoke @l_storeAdminUserEmailEventHandler :jm_receiveEmailInfo_2 (JR/sget 'UserEmailEventNameData "STOREGENERATINGSTATICPAGES") @l_storeAdminEmailInfo)
            (JR/invoke @l_adminUserEmailEventHandler :jm_receiveEmailInfo_2 (JR/sget 'UserEmailEventNameData "STOREGENERATINGSTATICPAGES") @l_adminEmailInfo))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :EMAILLOGGINGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this "email" @l_e)))) :else (throw jt)))))))

    
(defn jm_generateStaticPages_0 [this]
  (let [ l_contentType (volatile! nil) l_searchRequest (volatile! nil) l_success (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_contentType (JR/invoke (JR/scall 'AcceptableResponseGenerator :jm_getInstance_0) :jm_get_1 (JR/fget this :request)))
            (vreset! l_searchRequest (SearchRequest/jnew_6 nil (JR/fget this :searchParams) (JR/fget this :xslFile) @l_contentType (JR/invoke this :jm_getPropertiesHashMap_0) (JR/invoke this :jm_getPageContext_0)))
            (vreset! l_success (JR/invoke (JR/scall 'ProductListingFactory :jm_getInstance_1 @l_searchRequest) :jm_generateAll_1 (JR/fget this :storeName)))
            (JR/invoke this :jm_email_0)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_success this "generateStaticPages()")))
            (JR/jreturn @l_success))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to generate staticpages table")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "generateStaticPages()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))

    
(defn jm_makePublic_0 [this]
  (let [ l_storeFrontInterface (volatile! nil) l_fromAbPath (volatile! nil) l_toAbPath (volatile! nil) l_success (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_storeFrontInterface (JR/scall 'StoreFrontFactory :jm_getInstance_1 (JR/fget this :storeName)))
            (vreset! l_fromAbPath (AbPath/jnew_2 (str (JR/s (JR/invoke @l_storeFrontInterface :jm_getTestHtmlPath_0)) (JR/s (JR/invoke @l_storeFrontInterface :jm_getStaticPath_0))) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))
            (vreset! l_toAbPath (AbPath/jnew_2 (str (JR/s (str (JR/s (str (JR/s (JR/scall 'URLGLOBALS :jm_getWebappPath_0)) (JR/s (JR/invoke @l_storeFrontInterface :jm_getName_0)))) (JR/s (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :SEPARATOR)))) (JR/s (JR/invoke @l_storeFrontInterface :jm_getStaticPath_0))) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))
            (JR/invoke (JR/scall 'FileUtil :jm_getInstance_0) :jm_copy_2 @l_fromAbPath @l_toAbPath)
            (vreset! l_success "Made Public")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_success this "makePublic()")))
            (JR/jreturn @l_success))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to makePublic")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "makePublic()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))



