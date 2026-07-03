SELECT c.NAME AS name,
       COUNT(p.ID) AS project_count
FROM CLIENT c
JOIN PROJECT p ON c.ID = p.CLIENT_ID
GROUP BY c.NAME
ORDER BY project_count DESC;