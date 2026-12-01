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

(ns AuthenticationHelperUtil (:require-macros [JR]))

(JR/register 'AuthenticationHelperUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (AuthenticationHelperUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'AuthenticationHelperUtil)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (AuthenticationHelperUtil/jstatic_instance)))

    
(defn jm_isAuthorized_2 [this p_authenticationHelper p_filePath]
  (let [ l_authenticationHelper (volatile! p_authenticationHelper) l_filePath (volatile! p_filePath) l_endIndex (volatile! nil) l_fullPath (volatile! nil) l_downloadFilePermissions (volatile! nil) l_userRoles (volatile! nil) l_userRole (volatile! nil) l_basicUserRole (volatile! nil)]
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEWERROR))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget (JR/scall 'CommonLabels :jm_getInstance_0) :START)) (JR/s @l_filePath)) this "isAuthorized()")))
        (vreset! l_endIndex (JR/invoke (JR/scall 'HttpRequestUtil :jm_getInstance_0) :jm_getLastSeparatorIndex_1 @l_filePath))
        (vreset! l_fullPath (AbPath/jnew_2 (str (JR/s (JR/scall 'URLGLOBALS :jm_getWebappPath_0)) (JR/s (JR/invoke @l_filePath :jm_substring_2 0 @l_endIndex))) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))
        (vreset! l_downloadFilePermissions (HttpFilePermissions/jnew_1 @l_fullPath))
        (vreset! l_userRoles (JR/invoke @l_downloadFilePermissions :jm_getUserRoles_0))
        (vreset! l_userRole (JR/invoke @l_authenticationHelper :jm_getRole_0))
        (vreset! l_basicUserRole (JR/invoke @l_userRole :jm_getBasicUserRole_0))
        (if (JR/invoke @l_userRoles :jm_contains_1 @l_basicUserRole)
            (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Authorized" this "isAuthorized()")))
            true)
            (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Not Authorized: ") (JR/s (JR/to-string-of @l_basicUserRole))) this "isAuthorized()")))
            false))))
(JR/signature 'AuthenticationHelperUtil :jm_isAuthorized_2 "Ladmin/taghelpers/AuthenticationHelper;Ljava/lang/String;" 'jm_isAuthorized_2)



